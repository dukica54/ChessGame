package si.um.feri.dukaric.assets;

/** Imena regij v atlasu gameplay – točno ista kot imena PNG-jev v lwjgl3/assets-raw/gameplay. */
public class RegionNames {

    // Figure
    public static final String WHITE_KING = "white_king";
    public static final String WHITE_QUEEN = "white_queen";
    public static final String WHITE_ROOK = "white_rook";
    public static final String WHITE_BISHOP = "white_bishop";
    public static final String WHITE_KNIGHT = "white_knight";
    public static final String WHITE_PAWN = "white_pawn";
    public static final String BLACK_KING = "black_king";
    public static final String BLACK_QUEEN = "black_queen";
    public static final String BLACK_ROOK = "black_rook";
    public static final String BLACK_BISHOP = "black_bishop";
    public static final String BLACK_KNIGHT = "black_knight";
    public static final String BLACK_PAWN = "black_pawn";

    // Plošča in označbe
    public static final String SQUARE_LIGHT = "square_light";
    public static final String SQUARE_DARK = "square_dark";
    public static final String HIGHLIGHT_SELECTED = "highlight_selected";
    public static final String HIGHLIGHT_LAST_MOVE = "highlight_last_move";
    public static final String HIGHLIGHT_HINT = "highlight_hint";
    public static final String MOVE_DOT = "move_dot";
    public static final String CAPTURE_RING = "capture_ring";
    public static final String CHECK_GLOW = "check_glow";
    public static final String ARROW = "arrow";

    // Delci
    public static final String PARTICLE_SPARK = "particle_spark";
    public static final String PARTICLE_CONFETTI = "particle_confetti";
    public static final String PARTICLE_STAR = "particle_star";
    public static final String PARTICLE_SMOKE = "particle_smoke";

    // Ikone (bele – barvo nastaviš v kodi)
    public static final String ICON_BACK = "icon_back";
    public static final String ICON_SETTINGS = "icon_settings";
    public static final String ICON_FLIP = "icon_flip";
    public static final String ICON_UNDO = "icon_undo";
    public static final String ICON_HINT = "icon_hint";
    public static final String ICON_RESIGN = "icon_resign";
    public static final String ICON_DRAW = "icon_draw";
    public static final String ICON_WIFI = "icon_wifi";
    public static final String ICON_SOUND_ON = "icon_sound_on";
    public static final String ICON_SOUND_OFF = "icon_sound_off";
    public static final String ICON_HISTORY = "icon_history";
    public static final String ICON_PROFILE = "icon_profile";
    public static final String ICON_PLAY = "icon_play";
    public static final String ICON_CLOSE = "icon_close";
    public static final String ICON_ANALYSIS = "icon_analysis";
    public static final String ICON_PREV = "icon_prev";
    public static final String ICON_NEXT = "icon_next";

    // Pregled igre (ocene potez)
    public static final String CLASS_BRILLIANT = "class_brilliant";
    public static final String CLASS_GREAT = "class_great";
    public static final String CLASS_BEST = "class_best";
    public static final String CLASS_EXCELLENT = "class_excellent";
    public static final String CLASS_GOOD = "class_good";
    public static final String CLASS_BOOK = "class_book";
    public static final String CLASS_INACCURACY = "class_inaccuracy";
    public static final String CLASS_MISTAKE = "class_mistake";
    public static final String CLASS_MISS = "class_miss";
    public static final String CLASS_BLUNDER = "class_blunder";

    // Avatarji in ostalo
    public static final String AVATAR_PLAYER = "avatar_player";
    public static final String AVATAR_GUEST = "avatar_guest";
    /**
     * Datoteke bot_1.png ... bot_6.png: TexturePacker končnico "_N" razume kot indeks,
     * zato je v atlasu ena regija "bot" z indeksi 1-6 → atlas.findRegion(BOT, nivo).
     */
    public static final String BOT = "bot";
    public static final int BOT_COUNT = 6;
    public static final String LOGO = "logo";
    public static final String BACKGROUND = "background";
    public static final String PIXEL = "pixel";

    private RegionNames() { }
}
