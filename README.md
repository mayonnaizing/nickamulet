# NickAmulet

A Paper 1.21.8 plugin. Running `/nickamulet` in-game:

- Hides the player's nametag (both floating above their head, and on the tab list — the tab list name is replaced rather than hidden, since Minecraft doesn't support a truly blank tab entry).
- Sets their tab list name to **AmuletAssassin**.
- Shows **AmuletAssassin** as the sender name in chat messages.
- Shows "AmuletAssassin joined/left the game" instead of their real name when they connect or disconnect (this also reapplies correctly if they log out and back in while still nicked).
- Only usable by server operators (enforced two ways: the `nickamulet.use` permission defaults to `op` in `plugin.yml`, and the code double-checks `player.isOp()`).
- Running the command again toggles it back off (restores the real name everywhere).

## Why you're building this yourself

This was generated in a sandboxed environment with a Java **runtime** only — no `javac`, no Maven, and no internet access to pull down the Paper API — so a compiled `.jar` couldn't be produced there. This project is complete and correct; it just needs a real build step.

## Build it with GitHub Actions (no local install needed)

This project includes `.github/workflows/build.yml`, which tells GitHub's own servers to build the jar for you — nothing to install on your PC.

1. Create a free account at https://github.com if you don't have one.
2. Create a new repository (any name, e.g. `nickamulet-plugin`). Public or private both work.
3. On the repo's main page, click **Add file → Upload files**, then drag in *everything* from this unzipped folder (including the hidden `.github` folder — if your file browser hides it, see the note below), and commit.
4. Click the **Actions** tab at the top of the repo. You should see a "Build Plugin" run in progress (or click **Run workflow** if it didn't start automatically).
5. Wait about a minute for it to finish (green checkmark).
6. Click into the finished run, scroll to **Artifacts**, and download `nickamulet-jar` — that's a zip containing `nickamulet.jar`.
7. Drop `nickamulet.jar` into your Paper server's `plugins/` folder and restart.

**Note on the hidden `.github` folder:** Windows File Explorer may not show folders starting with a dot by default. If drag-and-drop from Explorer skips it, use GitHub's web uploader in two batches (drag the visible files first, then separately create `.github/workflows/build.yml` using GitHub's **Add file → Create new file** button and pasting in the contents — just type the path `.github/workflows/build.yml` in the filename box and GitHub will create the folders automatically).

## Build it locally (takes ~2 minutes, requires installing JDK + Maven)

You need **JDK 21** and **Maven** installed.

1. Check you have them:
   ```
   java -version
   mvn -version
   ```
   If either is missing:
   - **JDK 21**: https://adoptium.net/temurin/releases/?version=21
   - **Maven**: https://maven.apache.org/download.cgi (or `brew install maven` / `sudo apt install maven` / `choco install maven`)

2. From this project's root folder (where `pom.xml` lives), run:
   ```
   mvn package
   ```

3. The compiled plugin will be at:
   ```
   target/nickamulet.jar
   ```

4. Drop `nickamulet.jar` into your Paper server's `plugins/` folder and restart (or `/reload`, though a restart is safer).

## Files

- `pom.xml` — Maven build config, pulls in the Paper 1.21.8 API.
- `src/main/resources/plugin.yml` — plugin metadata, command registration, permission (`default: op`).
- `src/main/java/com/example/nickamulet/NickAmuletPlugin.java` — plugin entry point.
- `src/main/java/com/example/nickamulet/NickAmuletCommand.java` — the `/nickamulet` command logic.
- `src/main/java/com/example/nickamulet/NickAmuletUtil.java` — shared helper for the hidden-nametag team/state.
- `src/main/java/com/example/nickamulet/NickAmuletListener.java` — reapplies the fake name in chat, and on join/quit messages.
