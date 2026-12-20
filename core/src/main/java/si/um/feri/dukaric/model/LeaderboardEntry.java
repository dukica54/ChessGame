package si.um.feri.dukaric.model;

/** En vnos na lestvici: igralec in njegov rezultat (ocena/rating ter zmage, remiji, porazi). */
public class LeaderboardEntry {

    private String name;
    private String avatarRegion;   // ime regije v atlasu (avatar_player, avatar_guest, bot)
    private int avatarIndex;       // indeks regije (za bot_1..bot_6), sicer -1
    private int rating;
    private int wins;
    private int draws;
    private int losses;

    // Prazen konstruktor za branje iz JSON.
    public LeaderboardEntry() { }

    public LeaderboardEntry(String name, String avatarRegion, int avatarIndex,
                            int rating, int wins, int draws, int losses) {
        this.name = name;
        this.avatarRegion = avatarRegion;
        this.avatarIndex = avatarIndex;
        this.rating = rating;
        this.wins = wins;
        this.draws = draws;
        this.losses = losses;
    }

    public String getName() { return name; }
    public String getAvatarRegion() { return avatarRegion; }
    public int getAvatarIndex() { return avatarIndex; }
    public int getRating() { return rating; }
    public int getWins() { return wins; }
    public int getDraws() { return draws; }
    public int getLosses() { return losses; }
}
