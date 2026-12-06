package si.um.feri.dukaric.lwjgl3;

import com.badlogic.gdx.tools.texturepacker.TexturePacker;

import java.io.File;

public class AssetPacker {

    private static final boolean DRAW_DEBUG_OUTLINE = false;

    public static void main(String[] args) {
        // Deluje ne glede na to, ali je delovni direktorij koren projekta ali lwjgl3/
        boolean runFromRoot = new File("lwjgl3/assets-raw").exists();
        String rawAssetsPath = runFromRoot ? "lwjgl3/assets-raw" : "assets-raw";
        String assetsPath = runFromRoot ? "assets" : "../assets";

        TexturePacker.Settings settings = new TexturePacker.Settings();
        settings.debug = DRAW_DEBUG_OUTLINE;   // true = nariše obrobe okoli slik (za debug)
        settings.maxWidth = 2048;
        settings.maxHeight = 2048;
        settings.paddingX = 2;
        settings.paddingY = 2;
        settings.duplicatePadding = true;      // prepreči "krvavenje" robov pri skaliranju
        settings.filterMin = com.badlogic.gdx.graphics.Texture.TextureFilter.Linear;
        settings.filterMag = com.badlogic.gdx.graphics.Texture.TextureFilter.Linear;

        TexturePacker.process(settings,
            rawAssetsPath + "/gameplay",   // vhod
            assetsPath + "/gameplay",      // izhod
            "gameplay"                     // ime .atlas datoteke
        );

        // Če dodaš še UI atlas:
        // TexturePacker.process(settings, rawAssetsPath + "/ui", assetsPath + "/ui", "ui");

        System.out.println("Atlas ustvarjen v: " + new File(assetsPath).getAbsolutePath());
    }
}
