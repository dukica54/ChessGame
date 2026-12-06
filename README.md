# ♟ ChessMatija – šah za Android in desktop

Šahovska igra za **Android** in **desktop**, narejena v ogrodju **libGDX** (Java, Ashley, Scene2D, FreeType).
Igralec lahko igra proti prijatelju na isti napravi, proti računalniškim nasprotnikom (botom) različnih
težavnosti (od začetnika do velemojstra, močnejši boti uporabljajo motor Stockfish) ali proti drugemu
igralcu v lokalnem (LAN) omrežju. Po partiji lahko odpre **pregled igre**, kjer vidi natančnost
(accuracy) in oceno vsake poteze.

<!-- Skica igre na papirju (opcijsko): fotografijo shrani v docs/skica.jpg in odkomentiraj spodnjo vrstico. -->
<!-- ![Skica igre](docs/skica.jpg) -->

---

## Dinamika igre

*Kako igra poteka in kaj igralec doživlja.*

- Igra je **potezna** in namenjena **dvema igralcema**: človek proti človeku (ista naprava ali LAN) ali človek proti botu.
- Partija se začne v standardni začetni postavitvi. Beli je na potezi prvi, nato se igralca izmenjujeta.
- Partija ima tri faze: **otvoritev** (razvoj figur, boj za center), **središčnica** (taktika, napadi,
  žrtve) in **končnica** (promocija kmetov, mat).
- Pri igri na čas ima vsak igralec svojo **uro**, zato poleg razmišljanja čuti še časovni pritisk.
- Igralec napreduje tako, da premaguje vse močnejše **bote** (od "začetnika" do "velemojstra").
  Rezultati se beležijo v **profilu**, kjer se mu računa **ocena (rating)**.
- Po partiji igralec v **pregledu igre** vidi, kje je naredil napake (netočnost, napaka, spodrsljaj),
  katera bi bila najboljša poteza in kakšna je njegova skupna natančnost. Tako se uči in se k igri vrača.
- Partija se konča z **matom**, **predajo**, **pretekom časa** ali **remijem** (pat, dogovor,
  trikratna ponovitev pozicije, pravilo 50 potez, nezadostni material).

## Mehanika igre

*Pravila in interakcije: kaj igralec lahko naredi in kako se igra odzove.*

- **Šahovnica** 8 × 8, 16 belih in 16 črnih figur.
- **Premikanje**: igralec se dotakne (ali klikne) svoje figure, igra prikaže vse **legalne poteze**
  (pike na praznih poljih, obroči na poljih z nasprotnikovo figuro), nato se igralec dotakne ciljnega polja.
  Figuro lahko tudi **povleče**. Nelegalna poteza se zavrne z zvokom.
- **Premiki figur**: kralj (1 polje v vse smeri), dama (vodoravno, navpično, diagonalno), trdnjava
  (vodoravno, navpično), lovec (diagonalno), skakač (v obliki črke L, lahko preskakuje), kmet
  (naprej 1 polje ali 2 polji z začetnega polja, jemlje diagonalno).
- **Posebne poteze**: rokada (kratka in dolga), en passant, **promocija** kmeta (izbira figure v dialogu).
- **Šah**: napadeni kralj se obarva rdeče; igralec mora šah odstraniti.
- **Mat, pat in remi** igra zazna samodejno in jih prikaže v dialogu ob koncu partije.
- **Ura**: izbira časovne kontrole (npr. 3+2, 10+0 ali brez ure).
- **Boti**: računalnik izbere potezo glede na težavnost (naključna poteza, požrešni algoritem,
  lasten minimax z alfa-beta rezanjem ali Stockfish z omejeno močjo).
- **Pregled igre**: Stockfish oceni vsako pozicijo. Iz razlike med oceno pred potezo in po njej se
  izračunajo izguba, razvrstitev poteze in natančnost. Poteze iz baze otvoritev so označene kot "knjižne".
- **Gumbi med igro**: obrni šahovnico, razveljavi potezo (samo proti botu), namig, ponudi remi, predaj.

## Elementi igre

*Iz česa je igra sestavljena.*

- **Šahovnica**: svetla in temna polja, koordinate a–h in 1–8.
- **Figure**: kralj, dama, trdnjava, lovec, skakač in kmet, v beli in črni barvi.
- **Označbe**: izbrano polje, zadnja poteza, možne poteze, kralj v šahu.
- **HUD**: imeni in avatarja igralcev, ura, zajete figure, seznam potez (notacija SAN), ocena pozicije (eval bar).
- **Zasloni**: nalaganje, glavni meni, izbira bota, igra, pregled igre, zgodovina partij, profil,
  nastavitve, LAN preddverje.
- **Boti**: 6 nasprotnikov z imenom, avatarjem in oceno (rating).
- **Zvoki**: poteza, zajem, šah, rokada, promocija, neveljavna poteza, začetek in konec partije.
- **Efekti delcev**: iskrice ob zajemu, konfeti ob zmagi.
- **Glasba** v meniju (lahko se izklopi).

---

## Tehnologije

- libGDX 1.14 (projekt ustvarjen z gdx-liftoff), Java
- Platformi: **Desktop** (LWJGL3) in **Android**
- Razširitve: **Ashley** (ECS za šahovnico in figure), **FreeType**, **Tools** (TexturePacker, Hiero)
- **Scene2D** za menije, HUD in dialoge
- **Stockfish** (protokol UCI) za močnejše bote in pregled igre

## Struktura projekta

- `core` – skupna logika igre (šahovska pravila, zasloni, Ashley sistemi, Scene2D UI).
  - `assets` – `AssetPaths`, `AssetDescriptors`, `RegionNames` (vsi viri se nalagajo prek **ene** instance `AssetManager`).
- `lwjgl3` – desktop zaganjalnik.
  - `assets-raw/` – izvorne slike, iz katerih se zgradi TextureAtlas.
  - `AssetPacker` – s `TexturePacker` zapakira slike iz `assets-raw` v atlas (`.png` + `.atlas`).
- `android` – Android zaganjalnik.
- `assets` – končni viri igre: atlas, font (Hiero `.fnt` + `.png`), zvoki, glasba, sistemi delcev (`.p`).

## Zagon

- Desktop: `gradlew.bat lwjgl3:run` (Windows) ali `./gradlew lwjgl3:run`
- Android: v Android Studiu zaženi konfiguracijo `android`
- Ponovno pakiranje slik: `gradlew.bat lwjgl3:packAssets` (ali zaženi razred `AssetPacker` v modulu `lwjgl3`)
- Izvršljiv JAR: `gradlew.bat lwjgl3:jar` (rezultat v `lwjgl3/build/libs`)

## Viri in licence

Podroben seznam je v [`CREDITS.md`](CREDITS.md).

| Vir | Avtor | Licenca |
|---|---|---|
| Figure | Cburnett (Wikimedia Commons) | CC BY-SA 3.0 |
| Polja, označbe, ikone, značke, avatarji, logo, ozadje | lastno delo (s pomočjo UI) | – |
| Zvoki in glasba | lastno delo – sinteza (s pomočjo UI) | – |
| Font Nunito (Hiero BMFont `ui_font`) | The Nunito Project Authors | OFL 1.1 |
| Sistemi delcev (`capture.p`, `win.p`, `check.p`) | lastno delo | – |
| Scene2D skin (`uiskin`) | libGDX | Apache 2.0 |
| Stockfish | The Stockfish developers | GPLv3 |

## Uporaba umetne inteligence

*Izpolni se ob končni oddaji (10. 1. 2027): kateri deli igre so bili razviti s pomočjo umetne inteligence.*

- …
