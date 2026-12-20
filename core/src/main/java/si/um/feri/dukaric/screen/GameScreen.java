package si.um.feri.dukaric.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import si.um.feri.dukaric.common.GameManager;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Stack;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TiledDrawable;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import si.um.feri.dukaric.ChessGame;
import si.um.feri.dukaric.assets.AssetDescriptors;
import si.um.feri.dukaric.assets.RegionNames;
import si.um.feri.dukaric.config.GameConfig;

public class GameScreen extends ScreenAdapter {

    private final ChessGame game;
    private final AssetManager assetManager;

    private Viewport viewport;
    private Stage stage;

    private Skin skin;
    private TextureAtlas gameplayAtlas;

    // Vaja s kmeti. Beli gredo proti manjšim indeksom vrstic, črni proti večjim.
    private static final int WHITE = -1, BLACK = 1, EMPTY = 0;
    private final int[][] board = new int[8][8];
    private final Image[][] pieces = new Image[8][8];
    private final Image[][] tiles = new Image[8][8];
    private int turn = WHITE;
    private int selectedRow = -1, selectedCol;
    private Label status;

    public GameScreen(ChessGame game) {
        this.game = game;
        assetManager = game.getAssetManager();
    }

    @Override
    public void show() {
        game.playMusic(AssetDescriptors.GAME_MUSIC);
        viewport = new FitViewport(GameConfig.HUD_WIDTH, GameConfig.HUD_HEIGHT);
        stage = new Stage(viewport, game.getBatch());

        skin = assetManager.get(AssetDescriptors.UI_SKIN);
        gameplayAtlas = assetManager.get(AssetDescriptors.GAMEPLAY);

        stage.addActor(createUi());
        Gdx.input.setInputProcessor(stage);   // brez tega gumbi ne dobijo klikov
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0f, 0f, 0f, 1f);

        stage.act(delta);
        stage.draw();
    }

    @Override
    public void hide() {
        dispose();
    }

    @Override
    public void dispose() {
        stage.dispose();
    }

    private Actor createUi() {
        Table root = new Table();
        root.setFillParent(true);
        root.setBackground(new TiledDrawable(gameplayAtlas.findRegion(RegionNames.BACKGROUND)));

        status = new Label("Beli na potezi", skin, GameConfig.STYLE_NUNITO);
        root.add(status).padBottom(30f).row();

        boolean coordinates = GameManager.INSTANCE.isEnabled(GameManager.COORDINATES);
        Table squares = new Table();
        for (int col = 0; col < 8; col++) {
            board[2][col] = BLACK;
            board[4][col] = WHITE;
        }
        for (int row = 0; row < 8; row++) {
            if (coordinates) squares.add(coordinate(String.valueOf(8 - row))).width(22f);
            for (int col = 0; col < 8; col++) {
                squares.add(square(row, col)).size(50f);
            }
            squares.row();
        }
        if (coordinates) {
            squares.add();
            for (char file = 'a'; file <= 'h'; file++) squares.add(coordinate(String.valueOf(file)));
            squares.padRight(22f);
        }
        root.add(squares).row();

        TextButton back = new TextButton("NAZAJ", skin, GameConfig.STYLE_NUNITO);
        back.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.playSound(AssetDescriptors.CLICK_SOUND);
                game.setScreen(new MenuScreen(game));
            }
        });
        root.add(back).size(200f, 60f).padTop(40f);
        return root;
    }

    private Label coordinate(String text) {
        Label label = new Label(text, skin, GameConfig.STYLE_NUNITO);
        label.setFontScale(0.55f);
        label.setAlignment(Align.center);
        return label;
    }

    private Stack square(int row, int col) {
        Stack square = new Stack();
        boolean light = (row + col) % 2 == 0;
        Image tile = new Image(gameplayAtlas.findRegion(light ? RegionNames.SQUARE_LIGHT : RegionNames.SQUARE_DARK));
        tiles[row][col] = tile;
        resetTile(row, col);
        square.add(tile);
        Image piece = new Image();
        if (board[row][col] != EMPTY) {
            String name = board[row][col] == WHITE ? RegionNames.WHITE_PAWN : RegionNames.BLACK_PAWN;
            piece = new Image(gameplayAtlas.findRegion(name));
        }
        pieces[row][col] = piece;
        square.add(piece);
        square.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                select(row, col);
            }
        });
        return square;
    }

    private void resetTile(int row, int col) {
        if (GameManager.INSTANCE.isEnabled(GameManager.DARK_BOARD)) {
            tiles[row][col].setColor(0.65f, 0.7f, 0.8f, 1f);
        } else {
            tiles[row][col].setColor(1, 1, 1, 1);
        }
    }

    private void select(int row, int col) {
        if (board[row][col] == turn) {
            if (selectedRow != -1) resetTile(selectedRow, selectedCol);
            selectedRow = row;
            selectedCol = col;
            tiles[row][col].setColor(1, 0.7f, 0.2f, 1);
            return;
        }
        if (selectedRow == -1 || row != selectedRow + turn) return;

        boolean capture = board[row][col] != EMPTY;
        int distance = Math.abs(col - selectedCol);
        if (capture ? distance != 1 : distance != 0) return;

        Image from = pieces[selectedRow][selectedCol];
        pieces[row][col].setDrawable(from.getDrawable());
        from.setDrawable(null);
        resetTile(selectedRow, selectedCol);
        board[row][col] = turn;
        board[selectedRow][selectedCol] = EMPTY;
        selectedRow = -1;
        game.playSound(capture ? AssetDescriptors.CAPTURE_SOUND : AssetDescriptors.MOVE_SOUND);
        turn = -turn;
        status.setText(turn == WHITE ? "Beli na potezi" : "Črni na potezi");
    }
}
