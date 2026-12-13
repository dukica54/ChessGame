package si.um.feri.dukaric.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import si.um.feri.dukaric.ChessGame;
import si.um.feri.dukaric.assets.AssetDescriptors;
import si.um.feri.dukaric.assets.RegionNames;
import si.um.feri.dukaric.config.GameConfig;

public class IntroScreen extends ScreenAdapter {

    // velikost enega polja in cele šahovnice (v enotah sveta = pikslih HUD-a)
    private static final float CELL = 48f;
    private static final float BOARD_SIZE = CELL * 8;

    // časovnica animacije (v sekundah od začetka)
    private static final float KINGS_START = 1.0f;
    private static final float QUEEN_START = 1.6f;
    private static final float QUEEN_SLIDE_DURATION = 0.6f;
    private static final float MATE_TIME = QUEEN_START + QUEEN_SLIDE_DURATION;   // 2.2 s
    private static final float LOGO_START = MATE_TIME + 0.6f;                    // 2.8 s
    private static final float FADE_OUT_START = LOGO_START + 1.5f;               // 4.3 s

    private final ChessGame game;
    private final AssetManager assetManager;

    private Viewport viewport;
    private Stage stage;

    private TextureAtlas gameplayAtlas;
    private Sound checkSound;

    private float boardX;   // spodnji levi kot šahovnice
    private float boardY;

    private boolean introFinished = false;

    public IntroScreen(ChessGame game) {
        this.game = game;
        assetManager = game.getAssetManager();
    }

    @Override
    public void show() {
        viewport = new FitViewport(GameConfig.HUD_WIDTH, GameConfig.HUD_HEIGHT);
        stage = new Stage(viewport, game.getBatch());

        // viri so že naloženi v ChessGame.create() (finishLoading), tukaj jih le vzamemo
        gameplayAtlas = assetManager.get(AssetDescriptors.GAMEPLAY);
        checkSound = assetManager.get(AssetDescriptors.CHECK_SOUND);

        boardX = (GameConfig.HUD_WIDTH - BOARD_SIZE) / 2f;
        boardY = 170f;

        // VRSTNI RED dodajanja = vrstni red risanja (kasneje dodani igralci so nad prejšnjimi)
        createBoard();
        createKings();
        createQueen();
        createLogo();

        // na koncu cel oder (root) zbledi, nato nastavimo zastavico za menjavo zaslona
        stage.addAction(Actions.sequence(
            Actions.delay(FADE_OUT_START),
            Actions.fadeOut(0.5f),
            Actions.run(() -> introFinished = true)
        ));

        // klik ali dotik kjerkoli preskoči animacijo
        stage.addListener(new InputListener() {
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                introFinished = true;
                return true;
            }
        });
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.11f, 0.10f, 0.09f, 1f);

        stage.act(delta);   // posodobi vse akcije (animacije)
        stage.draw();

        // zaslon menjamo šele PO act/draw, da ne zavržemo odra sredi njegove posodobitve
        if (introFinished) {
            game.setScreen(new MenuScreen(game));
        }
    }

    @Override
    public void hide() {
        dispose();   // Game.setScreen() pokliče hide() starega zaslona
    }

    @Override
    public void dispose() {
        stage.dispose();
    }

    // ------------------------------------------------------------------ pomožne metode

    private float cellX(int col) {
        return boardX + col * CELL;
    }

    private float cellY(int row) {
        return boardY + row * CELL;
    }

    /** Ustvari figuro na polju (col, row). Na začetku je nevidna (alpha = 0). */
    private Image createPiece(String regionName, int col, int row) {
        Image piece = new Image(gameplayAtlas.findRegion(regionName));
        piece.setSize(CELL, CELL);
        piece.setOrigin(Align.center);   // vrtenje okoli središča
        piece.setPosition(cellX(col), cellY(row));
        piece.getColor().a = 0f;
        stage.addActor(piece);
        return piece;
    }

    // ------------------------------------------------------------------ 1. šahovnica

    private void createBoard() {
        TextureRegion lightRegion = gameplayAtlas.findRegion(RegionNames.SQUARE_LIGHT);
        TextureRegion darkRegion = gameplayAtlas.findRegion(RegionNames.SQUARE_DARK);

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                boolean light = (row + col) % 2 == 1;   // a1 je temno polje
                Image square = new Image(light ? lightRegion : darkRegion);
                square.setSize(CELL, CELL);
                square.setPosition(cellX(col), cellY(row));
                square.setOrigin(Align.center);
                square.setScale(0f);

                // polja z isto vsoto (row + col) ležijo na isti diagonali -> "val" čez šahovnico
                float delay = (row + col) * 0.05f;
                square.addAction(Actions.sequence(
                    Actions.delay(delay),
                    Actions.scaleTo(1f, 1f, 0.3f, Interpolation.swingOut)
                ));
                stage.addActor(square);
            }
        }
    }

    // ------------------------------------------------------------------ 2. kralja

    private void createKings() {
        Image whiteKing = createPiece(RegionNames.WHITE_KING, 6, 5);   // g6
        Image blackKing = createPiece(RegionNames.BLACK_KING, 7, 7);   // h8

        whiteKing.addAction(Actions.sequence(
            Actions.delay(KINGS_START),
            Actions.fadeIn(0.4f)
        ));

        blackKing.addAction(Actions.sequence(
            Actions.delay(KINGS_START),
            Actions.fadeIn(0.4f),
            Actions.delay(MATE_TIME - (KINGS_START + 0.4f)),        // počakamo, da dama pride na g7
            Actions.rotateBy(-90f, 0.5f, Interpolation.bounceOut)   // kralj se prevrne = mat
        ));
    }

    // ------------------------------------------------------------------ 3. dama da mat

    private void createQueen() {
        Image queen = createPiece(RegionNames.WHITE_QUEEN, 0, 0);   // a1

        queen.addAction(Actions.sequence(
            Actions.delay(QUEEN_START - 0.2f),
            Actions.fadeIn(0.2f),
            // a1 -> g7 je ena diagonala; pow3In = počasi začne, hitro "udari"
            Actions.moveTo(cellX(6), cellY(6), QUEEN_SLIDE_DURATION, Interpolation.pow3In),
            Actions.run(() -> checkSound.play())
        ));
    }

    // ------------------------------------------------------------------ 4. logo

    private void createLogo() {
        Image logo = new Image(gameplayAtlas.findRegion(RegionNames.LOGO));
        logo.setSize(400f, 156f);   // razmerje 512 x 200
        float targetX = (GameConfig.HUD_WIDTH - logo.getWidth()) / 2f;
        float targetY = GameConfig.HUD_HEIGHT - logo.getHeight() - 30f;

        logo.setPosition(targetX, GameConfig.HUD_HEIGHT);   // začne nad zgornjim robom
        logo.addAction(Actions.sequence(
            Actions.delay(LOGO_START),
            Actions.moveTo(targetX, targetY, 0.9f, Interpolation.bounceOut)   // pade in odskakuje
        ));
        stage.addActor(logo);
    }
}
