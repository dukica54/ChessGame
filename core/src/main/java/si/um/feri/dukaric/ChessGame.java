package si.um.feri.dukaric;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import si.um.feri.dukaric.common.GameManager;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.Logger;
import si.um.feri.dukaric.assets.AssetDescriptors;
import si.um.feri.dukaric.config.GameConfig;
import si.um.feri.dukaric.screen.IntroScreen;

/** Glavni razred igre – vsebuje EDINO instanco {@link AssetManager}. */
public class ChessGame extends Game {

    private AssetManager assetManager;   // EDINA instanca v celi igri
    private SpriteBatch batch;
    private Music music;

    @Override
    public void create() {
        Gdx.app.setLogLevel(Application.LOG_DEBUG);

        assetManager = new AssetManager();
        assetManager.getLogger().setLevel(Logger.DEBUG);

        // Delci uporabljajo slike iz atlasa – AssetManager to odvisnost (atlasFile) naloži sam
        assetManager.load(AssetDescriptors.GAMEPLAY);
        assetManager.load(AssetDescriptors.UI_FONT);
        assetManager.load(AssetDescriptors.UI_SKIN);

        assetManager.load(AssetDescriptors.MOVE_SOUND);
        assetManager.load(AssetDescriptors.CAPTURE_SOUND);
        assetManager.load(AssetDescriptors.CHECK_SOUND);
        assetManager.load(AssetDescriptors.CASTLE_SOUND);
        assetManager.load(AssetDescriptors.PROMOTE_SOUND);
        assetManager.load(AssetDescriptors.ILLEGAL_SOUND);
        assetManager.load(AssetDescriptors.GAME_START_SOUND);
        assetManager.load(AssetDescriptors.GAME_END_SOUND);
        assetManager.load(AssetDescriptors.CLICK_SOUND);
        assetManager.load(AssetDescriptors.MENU_MUSIC);
        assetManager.load(AssetDescriptors.GAME_MUSIC);

        assetManager.load(AssetDescriptors.CAPTURE_EFFECT);
        assetManager.load(AssetDescriptors.WIN_EFFECT);
        assetManager.load(AssetDescriptors.CHECK_EFFECT);

        assetManager.finishLoading();   // blokira, dokler se vse ne naloži

        batch = new SpriteBatch();

        registerCustomStyles();

        // Prvi zaslon igre – Game sam kliče show() / render() / resize() tega zaslona
        setScreen(new IntroScreen(this));
    }

    /**
     * Fonti v preobleki (skin) "shade" so zelo majhni, zato v Skin dodamo še lastna stila,
     * ki uporabljata naš Hiero font (Nunito). Uporaba: new Label("...", skin, GameConfig.STYLE_NUNITO)
     */
    private void registerCustomStyles() {
        Skin skin = assetManager.get(AssetDescriptors.UI_SKIN);
        BitmapFont font = assetManager.get(AssetDescriptors.UI_FONT);

        // Linear filter: font je lepši, ko ga povečamo/pomanjšamo (setFontScale)
        font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);

        Label.LabelStyle labelStyle = new Label.LabelStyle(font, Color.WHITE);
        skin.add(GameConfig.STYLE_NUNITO, labelStyle);

        // kopija privzetega stila gumba iz preobleke (ozadja gumba ostanejo), zamenjamo le font
        TextButton.TextButtonStyle buttonStyle =
            new TextButton.TextButtonStyle(skin.get(TextButton.TextButtonStyle.class));
        buttonStyle.font = font;
        skin.add(GameConfig.STYLE_NUNITO, buttonStyle);
    }

    public void playMusic(AssetDescriptor<Music> track) {
        Music next = assetManager.get(track);
        if (music != null && music != next) music.stop();
        music = next;
        if (GameManager.INSTANCE.isEnabled(GameManager.MUSIC)) {
            music.setLooping(true);
            music.setVolume(0.35f);
            if (!music.isPlaying()) music.play();
        } else {
            music.stop();
        }
    }

    public void playSound(AssetDescriptor<Sound> sound) {
        if (GameManager.INSTANCE.isEnabled(GameManager.SOUNDS)) {
            assetManager.get(sound).play();
        }
    }

    public AssetManager getAssetManager() {
        return assetManager;
    }

    public SpriteBatch getBatch() {
        return batch;
    }

    @Override
    public void dispose() {
        super.dispose();
        batch.dispose();
        assetManager.dispose();   // sprosti VSE vire naenkrat
    }
}
