package si.um.feri.dukaric.config;

/** Skupne nastavitve igre (velikost "sveta" za zaslone, imena lastnih stilov v Skin-u). */
public class GameConfig {

    // Velikost navideznega sveta za UI (enaka kot okno v Lwjgl3Launcher: 450 x 800, pokončno)
    public static final float HUD_WIDTH = 450f;
    public static final float HUD_HEIGHT = 800f;

    // Ime lastnega stila (Nunito font), ki ga v ChessGame dodamo v Skin
    public static final String STYLE_NUNITO = "nunito";

    private GameConfig() { }
}
