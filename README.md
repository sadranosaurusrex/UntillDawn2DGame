# UntillDawn 2D Game

A 2D Java survival game built with LibGDX and Gradle featuring multiple heroes, enemy types, account menus, abilities, and a scoreboard.

![Java 8](https://img.shields.io/badge/Java-8-ED8B00?logo=openjdk&logoColor=white)
![LibGDX](https://img.shields.io/badge/LibGDX-Game_Engine-E74A45?logo=libgdx&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-LWJGL3-02303A?logo=gradle&logoColor=white)

---

## English

### Overview

**UntillDawn** is a [libGDX](https://libgdx.com/) desktop project generated with [gdx-liftoff](https://github.com/libgdx/gdx-liftoff) using Gradle with `core` and `lwjgl3` modules. It implements a menu-driven 2D combat/survival game architecture with user authentication, hero selection, gameplay screens, ability tracking, hints, settings, and a persistent JSON profile/scoreboard setup.

> Note: The repository and Java package intentionally use the spelling `UntillDawn` (with double `l`).

### Features & Highlights

- **Account & Profile Flow** — Sign up, sign in, change password, and profile management screens/controllers (`SignupMenu`, `SigninMenu`, `ChangePasswordScreen`, `ProfileMenu`).
- **Pre-Game & Menus** — `MainMenu`, `PreGameMenu`, `GameMenu`, `SettingMenu`, `HintMenu`, `PauseMenu`, `Scoreboard`, and `AbilityDisplayScreen`.
- **Heroes & Enemies** — Sprite assets and enum models (`HeroType`, `EnemyType`) for:
  - Heroes: `Diamond`, `Scarlett`, `Shana`
  - Enemies: `Lamprey`, `Lurker`, `Sploder`
- **Gameplay Entities** — `LivingBeings` base model, `Hero`, `Enemy`, `Bullet`, `AbilityTracker`, `GameplayScreen`, and `GameScreen`.
- **UI Skins** — Bundled Scene2D UI skins under `assets/skins/`: `biological-attack` and `pixthulhu`.
- **Libraries** — `gdx-websockets` and `gson:2.10.1` configured in Gradle, plus Construo packaging and optional GraalVM Native Image configuration (`lwjgl3/nativeimage.gradle`).

### Project Structure

```text
UntillDawn2DGame/
├── assets/
│   ├── images/
│   │   ├── heroes/             # Diamond.png, Scarlett.png, Shana.png
│   │   └── enemies/            # Lamprey.PNG, Lurker.PNG, Sploder.PNG
│   ├── skins/
│   │   ├── biological-attack/  # LibGDX UI skin, fonts, icons
│   │   └── pixthulhu/          # LibGDX UI skin assets
│   └── libgdx.png
├── core/
│   ├── build.gradle
│   └── src/main/java/com/UntillDawn/
│       ├── Main.java
│       ├── Controllers/        # AbilityTracker, ChangePassword, Controller, HintMenu, MainMenu, PreGameMenu, ProfileMenu, Scoreboard, SettingMenu, SigninMenu, SignupMenu
│       ├── Models/             # Bullet, Enemy, GameAssetManager, Hero, HintModel, LivingBeings, Profile
│       │   └── Enums/          # EnemyType, HeroType
│       └── View/               # AbilityDisplayScreen, ChangePasswordScreen, GameMenu, GameScreen, GameplayScreen, HintMenu, MainMenu, PauseMenu, PreGameMenu, ProfileMenu, Scoreboard, SettingMenu, SigninMenu, SignupMenu
├── lwjgl3/
│   ├── build.gradle            # Main class: com.UntillDawn.lwjgl3.Lwjgl3Launcher
│   ├── nativeimage.gradle
│   └── src/main/java/com/UntillDawn/lwjgl3/
│       ├── Lwjgl3Launcher.java
│       └── StartupHelper.java
├── build.gradle
├── settings.gradle             # Includes 'lwjgl3' and 'core'
└── Sadra.json                  # Sample local profile/data file
```

### Prerequisites & Build / Run

- **JDK 8+** (`sourceCompatibility = 8`, `release = 8` in `lwjgl3/build.gradle`)
- **Gradle Wrapper** (`./gradlew` on Linux/macOS, `gradlew.bat` on Windows)

```bash
# Run the desktop application (working directory is automatically set to assets/)
./gradlew lwjgl3:run

# Windows
gradlew.bat lwjgl3:run

# Build all subprojects
./gradlew build

# Build runnable JAR (output in lwjgl3/build/libs/)
./gradlew lwjgl3:jar
```

Other useful Gradle tasks (from `build.gradle` and the gdx-liftoff template):
- `clean` — removes `build` folders (or scope per module, e.g., `core:clean`).
- `test` — runs unit tests (if any).
- `eclipse` / `cleanEclipse` and `idea` / `cleanIdea` — generate or remove IDE metadata.
- `lwjgl3:jarLinux`, `lwjgl3:jarMac`, `lwjgl3:jarWin` — platform-specific runnable JARs.
- Flags: `--continue`, `--daemon`, `--offline`, `--refresh-dependencies`.

### Credits

- Created by [@sadranosaurusrex](https://github.com/sadranosaurusrex)
- Generated with [gdx-liftoff](https://github.com/libgdx/gdx-liftoff) and built on [libGDX](https://libgdx.com/)
- UI skins: `biological-attack` and `pixthulhu` (see READMEs inside `assets/skins/`)

---

Maintained by [@sadranosaurusrex](https://github.com/sadranosaurusrex)
