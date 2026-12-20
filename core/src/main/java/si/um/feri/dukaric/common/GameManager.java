package si.um.feri.dukaric.common;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonWriter;
import si.um.feri.dukaric.assets.RegionNames;
import si.um.feri.dukaric.model.LeaderboardEntry;

public class GameManager {
    public static final GameManager INSTANCE = new GameManager();

    public static final String DARK_BOARD = "darkBoard";
    public static final String COORDINATES = "coordinates";
    public static final String MUSIC = "music";
    public static final String SOUNDS = "sounds";

    private final Preferences preferences = Gdx.app.getPreferences("chess-settings");
    private final FileHandle results = Gdx.files.local("leaderboard.json");
    private final Json json = new Json(JsonWriter.OutputType.json);

    private GameManager() {
        json.setUsePrototypes(false);
    }

    public boolean isEnabled(String key) {
        return preferences.getBoolean(key, !DARK_BOARD.equals(key));
    }

    public void setEnabled(String key, boolean enabled) {
        preferences.putBoolean(key, enabled);
        preferences.flush();
    }

    public void saveResults(Array<LeaderboardEntry> entries) {
        json.toJson(entries, Array.class, LeaderboardEntry.class, results);
    }

    public Array<LeaderboardEntry> loadResults() {
        if (!results.exists()) {
            saveResults(createEntries());
        }
        return new Array<>(json.fromJson(LeaderboardEntry[].class, results));
    }

    // Začasni rezultati, dokler igra še nima zaključka partije.
    private Array<LeaderboardEntry> createEntries() {
        Array<LeaderboardEntry> entries = new Array<>();
        entries.add(new LeaderboardEntry("Ana", RegionNames.AVATAR_GUEST, -1, 1795, 38, 15, 14));
        entries.add(new LeaderboardEntry("Matija", RegionNames.AVATAR_PLAYER, -1, 1840, 42, 8, 11));
        entries.add(new LeaderboardEntry("Velemojster", RegionNames.BOT, 6, 2210, 70, 9, 3));
        entries.add(new LeaderboardEntry("Luka", RegionNames.AVATAR_GUEST, -1, 1650, 30, 12, 20));
        entries.add(new LeaderboardEntry("Mojster", RegionNames.BOT, 5, 1980, 55, 14, 10));
        entries.add(new LeaderboardEntry("Sara", RegionNames.AVATAR_GUEST, -1, 1588, 27, 6, 22));
        entries.add(new LeaderboardEntry("Nejc", RegionNames.AVATAR_GUEST, -1, 1502, 19, 10, 21));
        entries.add(new LeaderboardEntry("Začetnik", RegionNames.BOT, 1, 800, 4, 2, 60));
        entries.add(new LeaderboardEntry("Eva", RegionNames.AVATAR_GUEST, -1, 1430, 15, 5, 18));
        entries.add(new LeaderboardEntry("Tim", RegionNames.AVATAR_GUEST, -1, 1105, 8, 3, 25));

        entries.add(new LeaderboardEntry("Maja", RegionNames.AVATAR_GUEST, -1, 1780, 36, 4, 11));
        entries.add(new LeaderboardEntry("Vid", RegionNames.AVATAR_GUEST, -1, 1697, 33, 5, 13));
        entries.add(new LeaderboardEntry("Nika", RegionNames.AVATAR_GUEST, -1, 1614, 30, 6, 15));
        entries.add(new LeaderboardEntry("Jan", RegionNames.AVATAR_GUEST, -1, 1531, 27, 7, 17));
        entries.add(new LeaderboardEntry("Zoja", RegionNames.AVATAR_GUEST, -1, 1448, 24, 8, 19));
        entries.add(new LeaderboardEntry("Jure", RegionNames.AVATAR_GUEST, -1, 1365, 21, 4, 21));
        entries.add(new LeaderboardEntry("Pia", RegionNames.AVATAR_GUEST, -1, 1282, 18, 5, 23));
        entries.add(new LeaderboardEntry("Gal", RegionNames.AVATAR_GUEST, -1, 1199, 15, 6, 25));
        entries.add(new LeaderboardEntry("Rok", RegionNames.AVATAR_GUEST, -1, 1116, 12, 7, 27));
        entries.add(new LeaderboardEntry("Tina", RegionNames.AVATAR_GUEST, -1, 1033, 9, 8, 29));
        return entries;
    }
}
