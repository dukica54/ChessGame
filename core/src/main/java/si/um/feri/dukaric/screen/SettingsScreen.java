package si.um.feri.dukaric.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import si.um.feri.dukaric.common.GameManager;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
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

public class SettingsScreen extends ScreenAdapter {

    private final ChessGame game;
    private final AssetManager assetManager;

    private Viewport viewport;
    private Stage stage;

    private Skin skin;
    private TextureAtlas gameplayAtlas;

    public SettingsScreen(ChessGame game) {
        this.game = game;
        assetManager = game.getAssetManager();
    }

    @Override
    public void show() {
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

        Label title = new Label("NASTAVITVE", skin, GameConfig.STYLE_NUNITO);
        title.setColor(1f, 0.84f, 0f, 1f);
        root.add(title).padBottom(36f).row();

        Table options = new Table();
        options.defaults().left().height(64f);
        options.add(option("Temna šahovnica", GameManager.DARK_BOARD)).row();
        options.add(option("Koordinate", GameManager.COORDINATES)).row();
        options.add(option("Glasba", GameManager.MUSIC)).row();
        options.add(option("Zvoki", GameManager.SOUNDS)).row();
        root.add(options).row();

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

    private CheckBox option(String text, String key) {
        CheckBox.CheckBoxStyle style = new CheckBox.CheckBoxStyle(skin.get(CheckBox.CheckBoxStyle.class));
        style.font = assetManager.get(AssetDescriptors.UI_FONT);
        CheckBox box = new CheckBox(text, style);
        box.getLabel().setFontScale(0.8f);
        box.getImageCell().size(32f).padRight(14f);
        box.setChecked(GameManager.INSTANCE.isEnabled(key));
        box.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                GameManager.INSTANCE.setEnabled(key, box.isChecked());
                if (GameManager.MUSIC.equals(key)) game.playMusic(AssetDescriptors.MENU_MUSIC);
                game.playSound(AssetDescriptors.CLICK_SOUND);
            }
        });
        return box;
    }
}
