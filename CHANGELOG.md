# Changelog

## 0.7.0 — 2026-12-02

A maintenance release: the libraries the app is built with, brought up to date; no new feature.

- Libraries updated: Android Gradle plugin 9.5.3, Kotlin 2.5.0, Compose BOM 2026.11.01, Lifecycle 2.11.1, ONNX Runtime 1.32.0, org.json 20260814 (tests only), Gradle 9.9.3. The app is now compiled against API 37.1; nothing changes on the phone.

## 0.6.1 — 2026-11-21

Fixes from a bug hunt over the whole app; no new feature.

- **No more crash when the phone's storage is full**: saving a finished game to the history, deleting from it, and Share all failed hard; the history is now left as it was, and Share sends the text alone.
- **Home screen scrolls** in split screen or with a large display size, where the last row of games could not be reached.
- **Draughts**: with an international game and an English checkers game both in progress, each has its own Resume link (only the latest could be resumed, and the other could be overwritten).
- **Engine clocks**: a chess engine restarted after you came back to a game (Gaia, Lc0, Rodent take a moment to load) no longer spends that time out of its thinking budget and loses on a short per-move clock; Sanmill no longer thinks twice as long as planned when its move closes a mill.
- **Undo with a time per move** gives the move to replay its full time again, in every game, instead of the little that was left.
- **Fox games**: a chain of captures may end on the point it started from (some three-goose captures were refused); the built-in opponent reports and prefers the shortest win correctly.
- **Chess**: Flip against the engine turns the names and clocks round with the board; a hint cancelled by playing at once no longer delays the engine's reply; c4ke and ice4 can no longer hang for half a minute when a search is cancelled at the wrong instant.
- Leaving the app while an engine was still unpacking its network (first game of shogi, mostly) no longer leaves that engine running in memory.
- Setup screens: the keyboard no longer covers the custom clock fields.
- `stockfish/build.sh`: stray lines before the script removed.

## 0.6.0 — 2026-11-21

Four new chess opponents. The download grows by about 200 MB (Gaia and ShashChess each carry a large network).

- **Chess**: two new opponents, **c4ke** 3.0 and **ice4** 6.1: complete engines written to fit in 4 KB, with a hand-written evaluation instead of a neural network, and still far stronger than any human. Strength by search depth, as for Reckless or Berserk.
- **Chess**: new opponent, **Gaia** 4.4 (Rust). Twenty levels, from about 580 Elo to grandmaster and then full strength: the low levels play like a beginner (they overlook moves and leave pieces hanging) instead of only searching less far.
- **Chess**: new opponent, **ShashChess** 42.3, a Stockfish derivative built on Alexander Shashin's theory. Four variants: one that picks its approach from the position, and the **Tal** (attack), **Capablanca** (strategic) and **Petrosian** (defence) styles. Elo 1320–3190 or full strength.

## 0.5.8 — 2026-11-20

Fixes from a full review of the code; no new feature.

- **Screens fit every window**: on short screens, with a large display size, in split screen and on tablets or foldables, the board shrinks instead of pushing the buttons off the screen; in a wide window the controls sit beside the board; the screen scrolls when nothing else fits.
- Clocks: a move made just after the flag fell now loses on time in hnefatafl, the fox games and shogi too; the Fischer increment is no longer lost when the engine moves while the app is in the background, in every game (it was chess only).
- Shogi: Undo or New game while the network is loading no longer leaves an old search running.
- Nine Men's Morris: Sanmill plays at the same strength before and after a Hint.
- The app comes back to the game in progress, or to the settings being edited, after Android closed it in the background, instead of the home screen.
- Draughts: Resume keeps its rule set until you leave the game.
- Backup: the game history is included in the Android backup and in a device transfer.
- Shogi KIF files and the clocks use Western digits whatever the language of the phone.
- Maia 3: a failure to load ONNX Runtime shows "Engine error" instead of closing the app.

## 0.5.7 — 2026-11-08

- **International draughts**: captures are written in standard notation in the move list and the hint ("21x23"), instead of also listing the taken men ("21x23x27x28").

## 0.5.6 — 2026-11-08

- Updated libraries: ONNX Runtime 1.31.1, Compose 2026.09, AndroidX Core 1.19.1, Kotlin coroutines 1.11.0.
- Built with Kotlin 2.4.21, Android Gradle Plugin 9.5.1 and Gradle 9.9.0. No change in how the app plays.

## 0.5.5 — 2026-10-15

- **Fully offline**: the app no longer has the Internet permission. ONNX Runtime (used by Maia 3) had added it along with a telemetry uploader; both are removed and its telemetry is turned off.
- Engines now follow their published releases: **Rodent V 1.2** and **Berserk 14**.
- Updated libraries: ONNX Runtime 1.31.0, chesslib 1.3.7.

## 0.5.4 — 2026-10-11

- **Launch screen**: shows the app icon exactly as on the home screen (board and queen, same proportions); the queen was blown up before.

## 0.5.3 — 2026-10-11

- **App icon**: the queen is larger on the home screen.
- **Launch screen**: shows the whole app icon (board and queen), with the same proportions as on the home screen, instead of an oversized queen.

## 0.5.2 — 2026-10-11

### New rules
- **Shogi**: entering-king win (27-point rule). When your king is in the enemy camp with enough pieces, a "Declare entering-king win" button ends the game; the engine declares too when it can. Recorded as 入玉勝ち in the KIF.
- **International draughts**: the FMJD endgame draws against a lone king (16 moves each with three pieces, 5 with two or one).
- **Lasker Morris**: a side with fewer than 3 men in total (board and hand) loses.

### Fixes
- Clocks: a move made just after the flag fell now loses on time; engines no longer run out of time after a pause or an undo (per-move and byoyomi clocks); a Fischer increment is no longer lost when the engine moves while the app is in the background; Undo in shogi no longer gives back byoyomi already used.
- Chess: a flag is a draw when the opponent cannot mate; no move can be made from the promotion dialog after the game ended.
- Shogi: a resumed game keeps its byoyomi and its start time (KIF header); Resign only on your own turn.
- Hnefatafl: a Hint search can no longer cause false repetitions; a side that cannot move loses; the end-of-game text names the right reason.
- Engines: Undo, New game and leaving the screen stop the engine at once (English checkers, hnefatafl, fox games, Nine Men's Morris); a cancelled search no longer delays the next move; an old engine start no longer affects a new game.
- Maia 3: no more possible crash when leaving the screen during a search; hints at full strength.
- Draughts, checkers and Morris: a half-entered capture or mill is cleared when the game ends; Flip moves the clocks with the board; Lasker games show their own title.
- Results: resigning or losing on time after an engine error records the right reason; no hint on a finished game.
- History: loaded off the main thread and refreshed when a game is added.

## 0.5.1 — 2026-10-11

- Built with Kotlin 2.3.20 (was 2.2.10). No change in how the app plays.

## 0.5.0 — 2026-10-11

- **Two players** in every game: a new Mode choice on the New game screen (vs Engine / Two players) lets two people take turns on one phone, with the clocks, Undo (one move at a time), Resign by the side to move, Hint and Share. Two-player games are kept in the history but left out of your stats.

## 0.4.0 — 2026-10-11

- **Hint button** in every game: the engine suggests a move at full strength (whatever level you play against); the move is highlighted on the board and written under it until you play.
- App icon: the queen is sized to fit the launch screen too.

## 0.3.2 — 2026-09-28

- **App icon**: just the chess queen, large and centred, so it reads the same on the home screen and in app lists.

## 0.3.1 — 2026-09-28

- **New app icon**: the chess queen and the draughts king side by side on a wood board.

## 0.3.0 — 2026-09-28

### New
- **History and stats**: every finished game is kept (up to 500). The History screen, from the home page, shows your overall score, the score per game and per opponent, and the list of games; each one opens with its moves, Share and Delete.
- **Share a game**: a share button in every game sends it as a file and as text, in the standard format of the game: **PGN** for chess and Chess960, **PDN** for draughts and English checkers, **KIF** for shogi, plain text for Nine Men's Morris, hnefatafl and fox games.

### Improvements
- International draughts and English checkers now have separate saves, so starting one no longer erases a game in progress in the other; Resume opens the most recent.
- Clocks refresh only when the displayed time changes, which saves battery.

## 0.2.0 — 2026-09-27

### Reliability
- An engine that stopped (killed in the background, or stuck) is restarted automatically; if it still fails, the error is shown with a **Retry** button and Undo stays available.
- Leaving a game stops its engine, so it no longer takes memory in the background; it restarts at the next move.
- Rotating the phone or switching dark mode no longer sends you back to the home screen.
- A saved game that cannot be read is discarded instead of crashing Resume.
- Hnefatafl and fox games no longer crash if the AI fails, and the hnefatafl AI respects very short clocks.

### Games
- Draughts: Scan and Moby Dam now get the right position after king moves (they could search a wrong one).
- Undo no longer gives back the time spent on the current move.
- Shogi: faster move handling, and leaving the app during byoyomi no longer refills the period.

### Size and security
- The APK is about 135 MB smaller (compressed networks, optimised code).
- Only saved games and settings are backed up, not the engine files.
- Engine sources are pinned to exact revisions and downloaded networks are checked by SHA-256.

## 0.1.1 — 2026-09-27

- **Full screen**: the status and navigation bars are hidden in every screen; swipe from the top or bottom edge to show them briefly. The area around the camera cutout stays clear.

## 0.1.0 — 2026-09-27

First release of GamesApp: board games played offline against real engines, everything bundled in the APK.

### Games
- **Chess**: standard chess or **Chess960**. Opponents: Stockfish 19 / 11, Leela Chess Zero (Bad Gyal, T1, Maia networks), Maia 3, Rodent V personalities, Reckless, PlentyChess, Berserk, Sunfish; Chess960 against Fairy-Stockfish.
- **Draughts**: International 10x10 (Scan, Moby Dam) and English checkers 8x8 (Marcher).
- **Shogi**: against Fairy-Stockfish with its shogi NNUE network. Kanji or letter pieces, drops, promotions, sennichite, byoyomi clocks.
- **Nine Men's Morris** and **Lasker Morris** (Sanmill).
- **Hnefatafl**: Copenhagen, Fetlar, Tawlbwrdd, Tablut, Sea Battle, Brandub (OpenTafl).
- **Fox games**: Fox and Hounds, Fox and Geese (13 and 17), Two Foxes, Asalto.

Every game has clocks (sudden death, Fischer, per move; byoyomi for shogi), undo, resign, rematch and save/resume.

The APK is large (~530 MB) because the engines' neural networks are bundled, so everything works offline.

Licenses and credits: see README.md and THIRD_PARTY.md (the app is GPL-3.0, as required by the engines it bundles).
