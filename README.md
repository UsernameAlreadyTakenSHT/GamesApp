<img src="branding/logo.svg" width="96" align="right" alt="">

# Games

> [!WARNING]
> For transparency: this project is developed with the help of AI (Claude Code). Review the code accordingly before relying on it.

> [!NOTE]
> Personal project: no store release is planned, releases are published on GitHub only. See [CHANGELOG.md](CHANGELOG.md) for what changed in each version.

Offline board games for Android, built with Jetpack Compose. Everything runs on the phone:
no account, no network, the engines are bundled in the APK.

<a href="https://github.com/UsernameAlreadyTakenSHT/GamesApp/releases/latest"><img src="branding/get-it-on-github.png" alt="Get it on GitHub" height="55"></a>
<a href="https://apps.obtainium.imranr.dev/redirect.html?r=obtainium%3A%2F%2Fadd%2Fhttps%3A%2F%2Fgithub.com%2FUsernameAlreadyTakenSHT%2FGamesApp"><img src="branding/get-it-on-obtainium.png" alt="Get it on Obtainium" height="55"></a>

Package: `io.github.usernamealreadytakensht.games` · minSdk 29 · ABIs: `arm64-v8a` (phones), `x86_64` (emulator).

## Games

| Game | Status |
|------|--------|
| **Chess** | Standard chess against the engines below, or **Chess960** (Fischer random: one of the 960 start positions drawn at random, same position kept for the rematch) against Fairy-Stockfish. Two-step setup (rules, colour and clock; then opponent). Clocks (sudden death, Fischer, per move), undo, engine thinking-time scale, resign, rematch with swapped colours, save/resume, last-move and check highlights, promotion picker. |
| **Draughts** | Two rule sets: **International** 10x10 (FMJD rules: mandatory maximum capture, flying kings) against Scan or Moby Dam, and **English checkers** 8x8 (American rules: no flying kings, men capture forward only, free choice of capture) against Marcher. Clocks, undo, resign, rematch, save/resume, multi-capture entry square by square (auto-completed when unambiguous). Both rule sets are pure Kotlin, verified by perft (depth 1–8 from the start position). |
| **Shogi** | Japanese chess against Fairy-Stockfish (levels 1–10 or full strength): drops of captured pieces, optional/forced promotion with a prompt, sennichite (fourfold repetition draws, perpetual check loses). Traditional kanji pieces or Latin letters; the board turns round when you play gote. Rules are pure Kotlin (`game/shogi/Shogi.kt`, nifu and uchifuzume included), verified by perft against Fairy-Stockfish (719731 at depth 4 from the start). Shogi clocks use **byoyomi** (main time, then a fixed period per move that resets after each move made in time; presets 10 s, 3|10 s … 30|60 s, or custom), besides the usual kinds. Undo, resign, rematch and save/resume as in the other games. |
| **Hnefatafl** | Six tafl variants against OpenTafl's AI: **Copenhagen** and **Fetlar** (11x11, corner escapes), **Tawlbwrdd** (11x11, weak king, edge escapes), **Tablut** and **Sea Battle** (9x9, edge escapes), **Brandub** (7x7). Rules and AI both come from OpenTafl, embedded in the app. Same clocks, undo, resign, rematch and save/resume as the other games. |
| **Fox games** | Five hunt games against the built-in "Reynard": **Fox and Hounds** (8x8, 1 vs 4, no captures — solved, the hounds win with perfect play), **Fox and Geese** (cross board, 1 vs 13), **Fox and Geese (17)**, **Two Foxes** (2 vs 17) and **Asalto** (2 officers vs 24 sepoys storming a fortress). Same clocks, undo, resign, rematch and save/resume. |
| **Nine Men's Morris** | Standard rules (nine men, sliding, flying at three men, mills remove a man outside a mill, draw by threefold repetition or fifty moves without a mill) and **Lasker Morris** (ten men, place or slide on every turn), against the Sanmill engine. Same clocks, undo, resign, rematch and save/resume as the other games. |

## Chess opponents

Picked in two steps: an engine, then a version / network, then a strength setting that
depends on how the engine can be limited.

<table>
<tr><td align="center" width="96"><img src="app/src/main/res/drawable-nodpi/logo_stockfish.png" height="64" alt=""><br><sub>Stockfish</sub></td><td align="center" width="96"><img src="app/src/main/res/drawable-nodpi/logo_shashchess.png" height="64" alt=""><br><sub>ShashChess</sub></td><td align="center" width="96"><img src="app/src/main/res/drawable-nodpi/logo_lc0.png" height="64" alt=""><br><sub>Leela Chess Zero</sub></td><td align="center" width="96"><img src="app/src/main/res/drawable-nodpi/logo_maia.png" height="64" alt=""><br><sub>Maia 3</sub></td><td align="center" width="96"><img src="app/src/main/res/drawable-nodpi/logo_rodent.png" height="64" alt=""><br><sub>Rodent V</sub></td><td align="center" width="96"><img src="docs/logos/engine_gaia.svg" height="64" alt=""><br><sub>Gaia</sub></td><td align="center" width="96"><img src="app/src/main/res/drawable-nodpi/logo_reckless.png" height="64" alt=""><br><sub>Reckless</sub></td></tr>
<tr><td align="center" width="96"><img src="docs/logos/engine_plenty.svg" height="64" alt=""><br><sub>PlentyChess</sub></td><td align="center" width="96"><img src="docs/logos/engine_berserk.svg" height="64" alt=""><br><sub>Berserk</sub></td><td align="center" width="96"><img src="app/src/main/res/drawable-nodpi/logo_c4ke.png" height="64" alt=""><br><sub>c4ke</sub></td><td align="center" width="96"><img src="app/src/main/res/drawable-nodpi/logo_ice4.png" height="64" alt=""><br><sub>ice4</sub></td><td align="center" width="96"><img src="app/src/main/res/drawable-nodpi/logo_sunfish.png" height="64" alt=""><br><sub>Sunfish</sub></td><td align="center" width="96"><img src="docs/logos/engine_fairy.svg" height="64" alt=""><br><sub>Fairy-Stockfish</sub></td></tr>
</table>

| Engine | Versions / networks | Strength setting | Range |
|--------|--------------------|------------------|-------|
| **Stockfish** | 19 (NNUE), 11 (last classical evaluation) | `UCI_Elo` | 1320–3190 (SF 19), 1350–2850 (SF 11), or Max |
| **ShashChess** 42.3 | Styles: ShashChess (picks its approach from the position), Tal, Capablanca, Petrosian | `UCI_Elo` | 1320–3190, or Max; a Stockfish derivative built on Shashin's theory, same network as Stockfish 19 |
| **Leela Chess Zero** 0.32.1 | Bad Gyal 8 (128x10), T1 256x10 distilled | Search nodes per move | 1 → 1000 nodes, or time-based |
| | Maia (1100 → 1900, one network per rating) | Human rating | Elo 1100–1900, no search: plays like a human of that level |
| **Maia 3** (5M) | Transformer exported to ONNX, runs in-process | Human rating | Elo 600–2600, no search: one model imitating any level |
| **Rodent V** (Go) | Personalities: Rodent, Tal, Tal (hybrid), Ampere, Chaotic, Hector, Nimzoid | `UCI_Elo` | 800–3000, or Max; each personality has its own style, network and opening book |
| **Gaia** 4.4 (Rust) | — | `Skill Level` | Levels 1–19 (about 580 → 2640 Elo by its authors' estimate), or Max; each level is a designed opponent, the low ones overlook moves and hang pieces |
| **Reckless** 0.9 (Rust) | — | Search depth | 1 → 20 plies, or time-based |
| **PlentyChess** 8.0 (C++) | — | Search depth | 1 → 20 plies, or time-based |
| **Berserk** 14 (C) | — | Search depth | 1 → 20 plies, or time-based |
| **c4ke** 3.0 (C++) | — | Search depth | 1 → 20 plies, or time-based; an engine whose compressed source fits in 4 KiB, hand-written evaluation |
| **ice4** 6.1 (C++) | — | Search depth | 1 → 20 plies, or time-based; the same feat in 4096 bytes |
| **Sunfish** 2026 | Kotlin port, runs in-process | Search depth | 1 → 20 plies, or time-based |
| **Fairy-Stockfish** (Chess960 only; also the shogi opponent) | Stockfish NNUE network (shogi: its own shogi network) | `UCI_Elo` | 500–2850, or Max |

Chess960 rules are chesslib's move generation plus Fischer-random castling written for this
app (`game/ChessSession.kt`: chesslib 1.3.x gets 960 castling wrong), checked by perft against
Fairy-Stockfish. Castling is played by tapping the rook (or the king's destination square).

Rough feel: the Maia models are the only opponents that play *like a human* (Maia 3 covers 600–2600, the Lc0 Maia networks 1100–1900). Stockfish's Elo
mode is adjustable but artificial (perfect moves with random errors). Gaia's levels sit in
between: an engine weakened on purpose in several ways at once (shallower search, cruder
evaluation, moves it fails to notice), the same at every level whatever the phone. The depth-limited
engines stay solid even at depth 1 (~1600+) because their evaluation is strong; they simply
stop seeing tactics. Sunfish is the genuinely weak one.

Engines run as separate processes over UCI (`lib*.so` files executed from the app's native
library directory); Sunfish is Kotlin code. Only one engine process lives at a time.

c4ke and ice4 are "4K" engines: what their authors publish is a self-extracting script of at
most 4096 bytes that compiles its own source. A phone has no compiler, so the app ships that
same source compiled ahead of time (about 750 KB each, unmodified). They understand only a
sliver of UCI (no `go depth`, no `go movetime`), so `TinyUciEngine` runs every search as
`go infinite` and sends `stop` itself, at the wanted depth or when the time is up.

## Draughts opponents

None of them has a rating limiter, so strength is a search depth (1 → 20) or time-based Max.

<table>
<tr><td align="center" width="96"><img src="docs/logos/engine_scan.svg" height="64" alt=""><br><sub>Scan</sub></td><td align="center" width="96"><img src="docs/logos/engine_mobydam.svg" height="64" alt=""><br><sub>Moby Dam</sub></td><td align="center" width="96"><img src="docs/logos/engine_marcher.svg" height="64" alt=""><br><sub>Marcher</sub></td></tr>
</table>

| Engine | Rules | Notes |
|--------|-------|-------|
| **Scan** 3.1 (C++) | International | Fabien Letouzey's computer-olympiad champion, over the Hub protocol (Scan's `protocol.txt`). Ships with its opening book and evaluation weights (~11 MB), no endgame bitbases. Book randomness on for variety. |
| **Moby Dam** (C) | International | Harm Jetten's engine, a notch below Scan, also over Hub. Evaluation tables and book (~1.5 MB). Launched with a 16 MiB transposition table (`-t 20`). |
| **Marcher** (C) | English checkers | Collin Kees' engine: alpha-beta with an NNUE evaluation, about KingsRow's strength (−50 Elo at 0.5 s/move by its author's tests). It has no command-line host, so `marcher/cli.c` adds a small stdin/stdout protocol; captures are played one jump per search, continued with the engine's `forced` square. Ships with its own 4-piece endgame database (~18 MB, ~4 MB compressed), generated at build time by the engine's `db_gen.c`. |

Rough feel: depth 1–3 drops material to simple shots, depth 6 is a solid club game, depth
12+ is far beyond human level.

## Nine Men's Morris

Two rule sets, both played natively by Sanmill (the app sends the matching UCI options):

| Variant | Men | Notes |
|---------|-----|-------|
| **Nine Men's Morris** | 9 | The classic: place, then slide, then fly at three men. |
| **Lasker Morris** | 10 | Emanuel Lasker's version: on every turn, place a man *or* slide one. |

Rules are pure Kotlin (`game/morris/Morris.kt`), verified by unit tests (geometry, mill and
removal rules, flying, the Lasker placing phase, game ends, notation). Strength is a search
depth (1 → 16) or time-based Max.

<table>
<tr><td align="center" width="96"><img src="app/src/main/res/drawable-nodpi/logo_sanmill.png" height="64" alt=""><br><sub>Sanmill</sub></td></tr>
</table>

| Engine | Notes |
|--------|-------|
| **Sanmill** (Rust) | The engine of the [Sanmill](https://github.com/calcitem/Sanmill) app (`tgf uci`), run as a process over its UCI dialect. Three of its search algorithms are exposed: **MTD(f)** (its default), **Alpha-beta**, and **MCTS** (Monte-Carlo, where the strength setting scales the simulations instead of the depth). The perfect-play database is not shipped. |

Rough feel: depth 1–3 misses simple mills, 5–6 is a solid opponent, 10+ is very hard to beat.

## Hnefatafl variants and opponent

<table>
<tr><td align="center" width="96"><img src="docs/logos/engine_opentafl.svg" height="64" alt=""><br><sub>OpenTafl</sub></td></tr>
</table>

| Variant | Board | Escape | Notes |
|---------|-------|--------|-------|
| **Copenhagen** | 11x11 | Corners | The modern tournament standard: strong king, shieldwall captures, edge forts. |
| **Fetlar** | 11x11 | Corners | The Fetlar Hnefatafl Panel rules: same forces, no shieldwall or edge forts. |
| **Tawlbwrdd** | 11x11 | Edges | Welsh: the king is weak (two attackers take him) and any edge square wins. |
| **Tablut** | 9x9 | Edges | Linnaeus' Sámi game: armed king, strong only on the throne. Shorter games. |
| **Sea Battle** | 9x9 | Edges | The king takes no part in captures at all. |
| **Brandub** | 7x7 | Corners | The Irish game, 8 vs 4 and a king: a couple of minutes per game. |

All six come from OpenTafl's own rule sets (`rules/…`), so the app only picks one and draws
the board at its size.

[OpenTafl](https://github.com/jslater89/OpenTafl) is written in Java, so it is not
cross-compiled: `opentafl/build.sh` copies its engine core (rules, notation, AI — about
18 k lines) into `opentafl/java/`, which the app compiles as an extra source set with a few
stubs (`opentafl/stubs/`) in place of the desktop terminal-UI classes it references. Its
`GameState` referees the game and `AiWorkspace` (iterative-deepening alpha-beta with
transposition, killer and history tables) is the opponent for every variant; strength is a
maximum depth (1 → 10) or time-based Max. Depth 1–2 overlooks captures, 4 plays a fair game,
6+ is strong. Unit tests check each variant's start position and board size, sliding moves,
corner restrictions, a custodial capture, notation and an engine move.

## Fox games

<table>
<tr><td align="center" width="96"><img src="docs/logos/engine_reynard.svg" height="64" alt=""><br><sub>Reynard (built in)</sub></td></tr>
</table>

| Variant | Board | Forces | Notes |
|---------|-------|--------|-------|
| **Fox and Hounds** | 8x8 dark squares | 1 vs 4 | Hounds move diagonally forward only, nothing is captured. The fox wins by reaching their back row. Solved: the hounds win with perfect play. |
| **Fox and Geese** | 33-point cross | 1 vs 13 | The fox jumps geese in chains; it wins once fewer than six geese remain, they win by cornering it. |
| **Fox and Geese (17)** | 33-point cross | 1 vs 17 | The older, harder setting. |
| **Two Foxes** | 33-point cross | 2 vs 17 | Two foxes, either may jump; they lose only when neither can move. |
| **Asalto** | 33-point cross | 2 vs 24 | Officers hold the nine-point fortress; sepoys only advance or move sideways and win by filling it, the officers by taking so many sepoys that it cannot be filled. |

No third-party engine: rules (`game/fox/Fox.kt`, geometry in `FoxBoard`, rules in `FoxVariant`) and the
opponent (`engine/fox/FoxEngine.kt`, iterative-deepening negamax with a transposition table)
are pure Kotlin. The games are small enough that depth 8+ is close to perfect play; strength
is the depth (1 → 20) or time-based Max. Unit tests cover the geometry of both boards, hound
and sepoy directions, fox jump chains, the Asalto fortress, game ends, notation and the
engine's tactics.

## Privacy

Games collects nothing: no analytics, no ads, no trackers, and no network access at all (the
`INTERNET` permission is removed from the manifest). Settings and saved games stay on the device.

## Build

The Android project builds with Android Studio as usual, **but the engine binaries and
networks are not committed** (they weigh ~475 MB per ABI). Generate them once with the
scripts below (Git Bash on Windows; they use the NDK from the Android SDK):

```
./stockfish/build.sh      # Stockfish 19 + 11
./shashchess/build.sh     # ShashChess (embeds the same network as Stockfish 19)
./lc0/build.sh            # Lc0 + Bad Gyal, T1 and Maia networks
./reckless/build.sh       # needs rustup (installed by the script's instructions)
./gaia/build.sh           # needs rustup too, and a host gcc; downloads Gaia's 113 MB network
./plentychess/build.sh    # needs a running x86_64 emulator (network pre-processing)
./berserk/build.sh
./c4ke/build.sh           # 4 KiB engine, compiled from its plain source
./ice4/build.sh           # 4096-byte engine, same (uses c4ke/shim)
./rodent/build.sh         # needs Go (a plain unzip of the official SDK is enough)
./sanmill/build.sh        # morris: Sanmill's Rust engine (rustup; see the script for the Windows quirks)
./opentafl/build.sh       # hnefatafl: copies OpenTafl's Java core into opentafl/java (no toolchain needed)
./marcher/build.sh        # English checkers: Marcher + its endgame database (generated on a running emulator)
./scan/build.sh           # draughts: Scan + its book/eval data
./mobydam/build.sh        # draughts: Moby Dam + eval tables/book
./fairy/build.sh          # Chess960 and shogi: Fairy-Stockfish (largeboards build)
```

Maia 3 is exported from the PyTorch checkpoint with `maia3/export_onnx.py` (needs a Python venv
with torch, onnx, onnxruntime, python-chess and the `maia3` package); the script also writes
`maia3/reference.json`, which the unit tests use to check the Kotlin encoder against Python.

Each script explains its own quirks (cross-files, thread stack sizes, network layouts).
The build produces one APK per ABI (`app-x86_64-debug.apk` for the emulator,
`app-arm64-v8a-debug.apk` for a phone).

## Credits & Licensing

See [THIRD_PARTY.md](THIRD_PARTY.md) for the full table. In short:

- **Logo icon**: pawn from [Tabler Icons](https://github.com/tabler/tabler-icons) (`chess-filled`), MIT License.
- Engines: [Stockfish](https://github.com/official-stockfish/Stockfish),
  [ShashChess](https://github.com/amchess/ShashChess),
  [Leela Chess Zero](https://github.com/LeelaChessZero/lc0),
  [PlentyChess](https://github.com/Yoshie2000/PlentyChess),
  [Berserk](https://github.com/jhonnold/berserk),
  [Sunfish](https://github.com/thomasahle/sunfish),
  [ice4](https://github.com/MinusKelvin/ice4),
  [Rodent V](https://github.com/nescitus/Rodent-V),
  [Fairy-Stockfish](https://github.com/fairy-stockfish/Fairy-Stockfish),
  [Gaia](https://github.com/jromang/gaiachess) (GPL-3.0-or-later),
  [Scan](https://github.com/rhalbersma/scan), [Moby Dam](https://github.com/rhalbersma/mobydam) — GPL-3.0;
  [Marcher](https://github.com/Stermere/Checkers-Engine),
  [c4ke](https://github.com/citrus610/c4ke) — MIT;
  [Reckless](https://github.com/codedeliveryservice/Reckless),
  [Sanmill](https://github.com/calcitem/Sanmill) — AGPL-3.0;
  [OpenTafl](https://github.com/jslater89/OpenTafl) — Free-As-In-Beer license (modified: the
  desktop UI classes its engine core references are replaced by stubs, see `opentafl/`).
- Networks: [Maia](https://github.com/CSSLab/maia-chess) (GPL-3.0),
  [Maia 3](https://github.com/CSSLab/maia3) (AGPL-3.0),
  [Bad Gyal](https://github.com/dkappe/leela-chess-weights), T1 256x10 (lczero.org),
  Fairy-Stockfish's chess (Stockfish nn-46832cfbead3) and shogi
  [NNUE networks](https://fairy-stockfish.github.io/nnue/),
  Gaia's [GaiaNet-T7](https://huggingface.co/jromanghf/gaiachess-networks) (embedded in its binary).
  The Maia authors ask that their papers be cited:
  [Aligning Superhuman AI with Human Behavior](https://arxiv.org/abs/2006.01855) (KDD 2020) and
  [Chessformer](https://arxiv.org/abs/2605.19091) (ICLR 2026).
- Logos: Stockfish icon by Klein Maetschke, Lc0 logo from lczero.org, Maia icon from the
  Maia platform, Reckless, Sunfish, Rodent V, ShashChess, ice4, c4ke and Sanmill logos from their repositories
  (the ice4 and c4ke banners are set on a plain square to fit the round badge). PlentyChess has
  no logo and Berserk's README art is from the manga (not ours to redistribute), so those two
  get original glyphs drawn for this app (a cornucopia and a double-bit axe), as do
  Fairy-Stockfish (sparkles, no logo upstream), Gaia (a globe: its own icon is built from a
  piece set its authors use with the artist's permission, which does not extend to this app) and the draughts engines Scan (radar sweep) and Moby Dam (sperm whale).
- Pieces: Cburnett chess set (GFDL / CC BY-SA 3.0), Antonsusi draughts stones (public domain),
  both from Wikimedia Commons — see [art/pieces/README.md](art/pieces/README.md). The hnefatafl,
  fox-game and shogi pieces and board icons are drawn for this app (shogi pieces are drawn in
  code, with the device's CJK font for the kanji).
- Rules: [chesslib](https://github.com/bhlangonijr/chesslib) (Apache-2.0).

Project licensed under the GPL-3.0 (see [LICENSE](LICENSE)), as required by the engines it bundles.
