package si.um.feri.dukaric.assets;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.assets.loaders.ParticleEffectLoader;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

/** Opisniki vseh virov, ki jih nalaga {@link com.badlogic.gdx.assets.AssetManager}. */
public class AssetDescriptors {

    public static final AssetDescriptor<TextureAtlas> GAMEPLAY =
        new AssetDescriptor<>(AssetPaths.GAMEPLAY_ATLAS, TextureAtlas.class);

    public static final AssetDescriptor<BitmapFont> UI_FONT =
        new AssetDescriptor<>(AssetPaths.UI_FONT, BitmapFont.class);

    public static final AssetDescriptor<Skin> UI_SKIN =
        new AssetDescriptor<>(AssetPaths.UI_SKIN, Skin.class);

    // Zvoki
    public static final AssetDescriptor<Sound> MOVE_SOUND =
        new AssetDescriptor<>(AssetPaths.MOVE_SOUND, Sound.class);
    public static final AssetDescriptor<Sound> CAPTURE_SOUND =
        new AssetDescriptor<>(AssetPaths.CAPTURE_SOUND, Sound.class);
    public static final AssetDescriptor<Sound> CHECK_SOUND =
        new AssetDescriptor<>(AssetPaths.CHECK_SOUND, Sound.class);
    public static final AssetDescriptor<Sound> CASTLE_SOUND =
        new AssetDescriptor<>(AssetPaths.CASTLE_SOUND, Sound.class);
    public static final AssetDescriptor<Sound> PROMOTE_SOUND =
        new AssetDescriptor<>(AssetPaths.PROMOTE_SOUND, Sound.class);
    public static final AssetDescriptor<Sound> ILLEGAL_SOUND =
        new AssetDescriptor<>(AssetPaths.ILLEGAL_SOUND, Sound.class);
    public static final AssetDescriptor<Sound> GAME_START_SOUND =
        new AssetDescriptor<>(AssetPaths.GAME_START_SOUND, Sound.class);
    public static final AssetDescriptor<Sound> GAME_END_SOUND =
        new AssetDescriptor<>(AssetPaths.GAME_END_SOUND, Sound.class);
    public static final AssetDescriptor<Sound> CLICK_SOUND =
        new AssetDescriptor<>(AssetPaths.CLICK_SOUND, Sound.class);

    // Glasba
    public static final AssetDescriptor<Music> MENU_MUSIC =
        new AssetDescriptor<>(AssetPaths.MENU_MUSIC, Music.class);
    public static final AssetDescriptor<Music> GAME_MUSIC =
        new AssetDescriptor<>(AssetPaths.GAME_MUSIC, Music.class);

    // Delci – slike vzame iz našega atlasa (ime slike v .p = ime regije)
    public static final AssetDescriptor<ParticleEffect> CAPTURE_EFFECT =
        new AssetDescriptor<>(AssetPaths.CAPTURE_EFFECT, ParticleEffect.class, particleParams());
    public static final AssetDescriptor<ParticleEffect> WIN_EFFECT =
        new AssetDescriptor<>(AssetPaths.WIN_EFFECT, ParticleEffect.class, particleParams());
    public static final AssetDescriptor<ParticleEffect> CHECK_EFFECT =
        new AssetDescriptor<>(AssetPaths.CHECK_EFFECT, ParticleEffect.class, particleParams());

    private static ParticleEffectLoader.ParticleEffectParameter particleParams() {
        ParticleEffectLoader.ParticleEffectParameter params =
            new ParticleEffectLoader.ParticleEffectParameter();
        params.atlasFile = AssetPaths.GAMEPLAY_ATLAS;
        return params;
    }

    private AssetDescriptors() { }
}
