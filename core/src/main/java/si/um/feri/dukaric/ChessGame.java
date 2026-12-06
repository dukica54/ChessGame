package si.um.feri.dukaric;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Logger;
import si.um.feri.dukaric.assets.AssetDescriptors;

/** Glavni razred igre – vsebuje EDINO instanco {@link AssetManager}. */
public class ChessGame extends Game {

    private AssetManager assetManager;   // EDINA instanca v celi igri
    private SpriteBatch batch;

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

        assetManager.load(AssetDescriptors.CAPTURE_EFFECT);
        assetManager.load(AssetDescriptors.WIN_EFFECT);
        assetManager.load(AssetDescriptors.CHECK_EFFECT);

        assetManager.finishLoading();   // blokira, dokler se vse ne naloži

        batch = new SpriteBatch();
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
