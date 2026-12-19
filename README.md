# UntillDawn 2D Game

A 2D Java survival game built with LibGDX and Gradle featuring multiple heroes, enemy types, account menus, abilities, and a scoreboard.

بازی دوبعدی بقا ساخته‌شده با Java، LibGDX و Gradle با چندین قهرمان، دشمنان متنوع، منوهای کاربری، قابلیت‌ها و جدول امتیازات.

![Java 8](https://img.shields.io/badge/Java-8-ED8B00?logo=openjdk&logoColor=white)
![LibGDX](https://img.shields.io/badge/LibGDX-Game_Engine-E74A45?logo=libgdx&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-LWJGL3-02303A?logo=gradle&logoColor=white)

[English](#english) · [فارسی](#persian)

---

<a id="english"></a>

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

<a id="persian"></a>
<div dir="rtl">

## فارسی

### معرفی

**UntillDawn** یک پروژه دسکتاپ [libGDX](https://libgdx.com/) است که با [gdx-liftoff](https://github.com/libgdx/gdx-liftoff) و ساختار چندماژوله Gradle (`core` و `lwjgl3`) ساخته شده است. این پروژه معماری یک بازی دوبعدی مبتنی بر منو را با سیستم احراز هویت، انتخاب قهرمان، صفحات گیم‌پلی، پیگیری قابلیت‌ها، راهنما، تنظیمات و فایل JSON پروفایل/امتیازات پیاده‌سازی می‌کند.

> نکته: نام مخزن و پکیج جاوا عمداً با املای `UntillDawn` (با دو `l`) نوشته شده است.

### ویژگی‌ها و قابلیت‌ها

- **حساب کاربری و پروفایل** — صفحات و کنترلرهای ثبت‌نام، ورود، تغییر رمز عبور و مدیریت پروفایل (`SignupMenu`، `SigninMenu`، `ChangePasswordScreen`، `ProfileMenu`).
- **منوها و پیش از بازی** — `MainMenu`، `PreGameMenu`، `GameMenu`، `SettingMenu`، `HintMenu`، `PauseMenu`، `Scoreboard` و `AbilityDisplayScreen`.
- **قهرمانان و دشمنان** — دارایی‌های تصویری و Enumهای `HeroType` و `EnemyType` برای:
  - قهرمانان: `Diamond`، `Scarlett`، `Shana`
  - دشمنان: `Lamprey`، `Lurker`، `Sploder`
- **موجودیت‌های گیم‌پلی** — کلاس پایه `LivingBeings`، `Hero`، `Enemy`، `Bullet`، `AbilityTracker`، `GameplayScreen` و `GameScreen`.
- **پوسته‌های رابط کاربری** — پوسته‌های Scene2D شامل `biological-attack` و `pixthulhu` در مسیر `assets/skins/`.
- **کتابخانه‌ها** — `gdx-websockets` و `gson:2.10.1` در Gradle، همراه با بسته‌بندی Construo و پیکربندی اختیاری GraalVM Native Image (`lwjgl3/nativeimage.gradle`).

### ساختار پروژه

<div dir="ltr">

```text
UntillDawn2DGame/
├── assets/
│   ├── images/
│   │   ├── heroes/             # Diamond.png, Scarlett.png, Shana.png
│   │   └── enemies/            # Lamprey.PNG, Lurker.PNG, Sploder.PNG
│   ├── skins/
│   │   ├── biological-attack/  # پوسته UI، فونت‌ها و آیکون‌های LibGDX
│   │   └── pixthulhu/          # دارایی‌های پوسته pixthulhu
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
│   ├── build.gradle            # کلاس اصلی: com.UntillDawn.lwjgl3.Lwjgl3Launcher
│   ├── nativeimage.gradle
│   └── src/main/java/com/UntillDawn/lwjgl3/
│       ├── Lwjgl3Launcher.java
│       └── StartupHelper.java
├── build.gradle
├── settings.gradle             # شامل 'lwjgl3' و 'core'
└── Sadra.json                  # فایل نمونه پروفایل/داده محلی
```

</div>

### پیش‌نیازها و اجرا

- **JDK 8+** (`sourceCompatibility = 8` و `release = 8` در `lwjgl3/build.gradle`)
- **Gradle Wrapper** (`./gradlew` در لینوکس/مک و `gradlew.bat` در ویندوز)

<div dir="ltr">

```bash
# اجرای برنامه دسکتاپ (مسیر کاری به‌صورت خودکار روی assets/ تنظیم می‌شود)
./gradlew lwjgl3:run

# اجرا در ویندوز
gradlew.bat lwjgl3:run

# بیلد همه زیرپروژه‌ها
./gradlew build

# ساخت فایل JAR قابل اجرا (خروجی در lwjgl3/build/libs/)
./gradlew lwjgl3:jar
```

</div>

سایر تسک‌های کاربردی Gradle:
- `clean` — حذف پوشه‌های `build` (یا به‌صورت ماژول‌بندی، مثلاً `core:clean`).
- `test` — اجرای تست‌های واحد (در صورت وجود).
- `eclipse` / `cleanEclipse` و `idea` / `cleanIdea` — تولید یا حذف فایل‌های IDE.
- `lwjgl3:jarLinux`، `lwjgl3:jarMac`، `lwjgl3:jarWin` — ساخت JAR مخصوص هر سیستم‌عامل.
- پرچم‌ها: `--continue`، `--daemon`، `--offline` و `--refresh-dependencies`.

### سازندگان و منابع

- ساخته‌شده توسط [@sadranosaurusrex](https://github.com/sadranosaurusrex)
- تولیدشده با [gdx-liftoff](https://github.com/libgdx/gdx-liftoff) و مبتنی بر [libGDX](https://libgdx.com/)
- پوسته‌های رابط کاربری: `biological-attack` و `pixthulhu` (جزئیات در README داخل `assets/skins/`)

</div>

---

Maintained by [@sadranosaurusrex](https://github.com/sadranosaurusrex)
