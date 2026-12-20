package si.um.feri.dukaric.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TiledDrawable;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import si.um.feri.dukaric.ChessGame;
import si.um.feri.dukaric.assets.AssetDescriptors;
import si.um.feri.dukaric.assets.RegionNames;
import si.um.feri.dukaric.config.GameConfig;

/** Glavni meni: IGRAJ, LESTVICA, NASTAVITVE, IZHOD. */
public class MenuScreen extends ScreenAdapter {

    private final ChessGame game;
    private final AssetManager assetManager;

    private Viewport viewport;
    private Stage stage;

    private Skin skin;
    private TextureAtlas gameplayAtlas;

    public MenuScreen(ChessGame game) {
        this.game = game;
        assetManager = game.getAssetManager();
    }

    @Override
    public void show() {
        game.playMusic(AssetDescriptors.MENU_MUSIC);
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
        Table table = new Table();
        table.setFillParent(true);   // tabela zavzame cel oder
        // TiledDrawable sliko ponavlja (tlakuje) namesto da bi jo raztegnil
        table.setBackground(new TiledDrawable(gameplayAtlas.findRegion(RegionNames.BACKGROUND)));

        Image logo = new Image(gameplayAtlas.findRegion(RegionNames.LOGO));
        logo.setScaling(Scaling.fit);   // ohrani razmerje stranic

        TextButton playButton = new TextButton("IGRAJ", skin, GameConfig.STYLE_NUNITO);
        playButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.playSound(AssetDescriptors.CLICK_SOUND);
                game.setScreen(new GameScreen(game));
            }
        });

        TextButton leaderboardButton = new TextButton("LESTVICA", skin, GameConfig.STYLE_NUNITO);
        leaderboardButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.playSound(AssetDescriptors.CLICK_SOUND);
                game.setScreen(new LeaderboardScreen(game));
            }
        });

        TextButton settingsButton = new TextButton("NASTAVITVE", skin, GameConfig.STYLE_NUNITO);
        settingsButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.playSound(AssetDescriptors.CLICK_SOUND);
                game.setScreen(new SettingsScreen(game));
            }
        });

        TextButton quitButton = new TextButton("IZHOD", skin, GameConfig.STYLE_NUNITO);
        quitButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                Gdx.app.exit();
            }
        });

        Table buttonTable = new Table();
        buttonTable.defaults().width(260f).height(64f).padBottom(18f);   // velja za VSE celice
        buttonTable.add(playButton).row();
        buttonTable.add(leaderboardButton).row();
        buttonTable.add(settingsButton).row();
        buttonTable.add(quitButton).row();

        Label footer = new Label("ChessMatija", skin, GameConfig.STYLE_NUNITO);
        footer.setFontScale(0.6f);
        footer.getColor().a = 0.6f;

        table.add(logo).width(380f).height(148f).padBottom(50f).row();
        table.add(buttonTable).row();
        table.add(footer).padTop(40f);

        // majhna animacija ob prihodu: gumbi se drug za drugim prikažejo
        int index = 0;
        for (Actor button : buttonTable.getChildren()) {
            button.getColor().a = 0f;
            button.addAction(Actions.sequence(
                Actions.delay(0.1f + index * 0.12f),
                Actions.fadeIn(0.3f)
            ));
            index++;
        }

        return table;
    }
}
