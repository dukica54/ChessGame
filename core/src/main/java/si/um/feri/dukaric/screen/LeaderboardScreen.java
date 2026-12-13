package si.um.feri.dukaric.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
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
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TiledDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Scaling;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import si.um.feri.dukaric.ChessGame;
import si.um.feri.dukaric.assets.AssetDescriptors;
import si.um.feri.dukaric.assets.RegionNames;
import si.um.feri.dukaric.config.GameConfig;
import si.um.feri.dukaric.model.LeaderboardEntry;

/** Lestvica igralcev (zaenkrat "hard-coded" podatki) in gumb za vrnitev v meni. */
public class LeaderboardScreen extends ScreenAdapter {

    // širine stolpcev – ENAKE za glavo in za vsako vrstico, zato so stolpci poravnani
    private static final float COL_RANK = 36f;
    private static final float COL_AVATAR = 36f;
    private static final float COL_NAME = 140f;
    private static final float COL_WDL = 104f;
    private static final float COL_RATING = 72f;
    private static final float ROW_HEIGHT = 42f;
    private static final float ROW_FONT_SCALE = 0.62f;
    private static final float HEADER_FONT_SCALE = 0.5f;

    private static final String CURRENT_PLAYER = "Matija";   // vrstica trenutnega igralca je poudarjena

    private static final Color GOLD = new Color(1f, 0.84f, 0f, 1f);
    private static final Color SILVER = new Color(0.78f, 0.80f, 0.84f, 1f);
    private static final Color BRONZE = new Color(0.85f, 0.55f, 0.25f, 1f);
    private static final Color HEADER_COLOR = new Color(0.65f, 0.75f, 0.55f, 1f);

    private final ChessGame game;
    private final AssetManager assetManager;

    private Viewport viewport;
    private Stage stage;

    private Skin skin;
    private TextureAtlas gameplayAtlas;
    private Sound clickSound;

    public LeaderboardScreen(ChessGame game) {
        this.game = game;
        assetManager = game.getAssetManager();
    }

    @Override
    public void show() {
        viewport = new FitViewport(GameConfig.HUD_WIDTH, GameConfig.HUD_HEIGHT);
        stage = new Stage(viewport, game.getBatch());

        skin = assetManager.get(AssetDescriptors.UI_SKIN);
        gameplayAtlas = assetManager.get(AssetDescriptors.GAMEPLAY);
        clickSound = assetManager.get(AssetDescriptors.CLICK_SOUND);

        stage.addActor(createUi());
        Gdx.input.setInputProcessor(stage);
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

    // ------------------------------------------------------------------ podatki

    /** "Hard-coded" rezultati – kasneje jih bomo brali iz Preferences/datoteke. */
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

        // razvrstimo po oceni padajoče (najboljši na vrhu) -> mesto (#) izračunamo, ne vpisujemo
        entries.sort((a, b) -> Integer.compare(b.getRating(), a.getRating()));
        return entries;
    }

    // ------------------------------------------------------------------ UI

    private Actor createUi() {
        Table root = new Table();
        root.setFillParent(true);
        root.setBackground(new TiledDrawable(gameplayAtlas.findRegion(RegionNames.BACKGROUND)));
        root.top().padTop(40f);

        Label title = new Label("LESTVICA", skin, GameConfig.STYLE_NUNITO);
        title.setFontScale(1.4f);
        title.setColor(GOLD);

        Label subtitle = new Label("Najboljši igralci", skin, GameConfig.STYLE_NUNITO);
        subtitle.setFontScale(0.7f);
        subtitle.getColor().a = 0.7f;

        // panel s temnim prosojnim ozadjem ("white" je 1x1 bela regija v atlasu preobleke)
        Table panel = new Table();
        panel.setBackground(skin.newDrawable("white", new Color(0f, 0f, 0f, 0.6f)));
        panel.pad(8f);

        panel.add(createRow("#", null, "IGRALEC", "Z / R / P", "OCENA",
            HEADER_COLOR, null, HEADER_FONT_SCALE)).row();
        panel.add(new Image(skin.newDrawable("white", HEADER_COLOR)))   // ločilna črta
            .height(2f).fillX().padTop(4f).padBottom(6f).row();

        Table rows = new Table();
        Array<LeaderboardEntry> entries = createEntries();
        for (int i = 0; i < entries.size; i++) {
            LeaderboardEntry entry = entries.get(i);
            int rank = i + 1;

            Drawable background;
            if (entry.getName().equals(CURRENT_PLAYER)) {
                background = skin.newDrawable("white", new Color(0.35f, 0.55f, 0.25f, 0.6f));
            } else if (i % 2 == 0) {   // izmenične barve vrstic ("zebra") za boljšo berljivost
                background = skin.newDrawable("white", new Color(1f, 1f, 1f, 0.08f));
            } else {
                background = null;
            }

            Table row = createRow(
                String.valueOf(rank),
                new Image(gameplayAtlas.findRegion(entry.getAvatarRegion(), entry.getAvatarIndex())),
                entry.getName(),
                entry.getWins() + " / " + entry.getDraws() + " / " + entry.getLosses(),
                String.valueOf(entry.getRating()),
                rankColor(rank),
                background,
                ROW_FONT_SCALE
            );

            // vrstice se prikažejo ena za drugo
            row.getColor().a = 0f;
            row.addAction(Actions.sequence(Actions.delay(i * 0.06f), Actions.fadeIn(0.25f)));

            rows.add(row).padBottom(2f).row();
        }

        panel.add(rows);

        TextButton backButton = new TextButton("NAZAJ", skin, GameConfig.STYLE_NUNITO);
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                clickSound.play();
                game.setScreen(new MenuScreen(game));
            }
        });

        root.add(title).row();
        root.add(subtitle).padBottom(20f).row();
        root.add(panel).row();
        root.add(backButton).width(200f).height(60f).padTop(30f);

        return root;
    }

    /**
     * Ena vrstica lestvice. Vsak stolpec ima fiksno širino, besedilo pa je v celici poravnano
     * (številke desno, ime levo, Z/R/P na sredino) – tako so vsi stolpci lepo pod sabo.
     */
    private Table createRow(String rank, Image avatar, String name, String wdl, String rating,
                            Color color, Drawable background, float fontScale) {
        Table row = new Table();
        row.setBackground(background);   // null = brez ozadja
        row.defaults().height(ROW_HEIGHT).fillX().padLeft(3f).padRight(3f);

        row.add(createLabel(rank, color, Align.right, fontScale)).width(COL_RANK);

        if (avatar != null) {
            avatar.setScaling(Scaling.fit);
            row.add(avatar).width(COL_AVATAR).height(30f);
        } else {
            row.add().width(COL_AVATAR);   // prazna celica, da se stolpci ne zamaknejo
        }

        Label nameLabel = createLabel(name, color, Align.left, fontScale);
        nameLabel.setEllipsis(true);       // predolgo ime se konča s "..."
        row.add(nameLabel).width(COL_NAME);

        row.add(createLabel(wdl, Color.LIGHT_GRAY, Align.center, fontScale)).width(COL_WDL);
        row.add(createLabel(rating, color, Align.right, fontScale)).width(COL_RATING);
        return row;
    }

    private Label createLabel(String text, Color color, int alignment, float fontScale) {
        Label label = new Label(text, skin, GameConfig.STYLE_NUNITO);
        label.setFontScale(fontScale);
        label.setColor(color);
        label.setAlignment(alignment);
        return label;
    }

    private Color rankColor(int rank) {
        switch (rank) {
            case 1: return GOLD;
            case 2: return SILVER;
            case 3: return BRONZE;
            default: return Color.WHITE;
        }
    }
}
