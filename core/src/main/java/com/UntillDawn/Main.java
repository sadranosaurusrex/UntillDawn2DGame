package com.UntillDawn;

import com.UntillDawn.Models.Enums.HeroType;
import com.UntillDawn.Models.GameAssetManager;
import com.UntillDawn.Models.Profile;
import com.UntillDawn.View.GameScreen;
import com.UntillDawn.View.MainMenu;
import com.UntillDawn.View.SigninMenu;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Main extends Game {
    private Profile profile = new Profile();
    private static Main instance;
    private static SpriteBatch batch;

    private GameScreen gameScreen = null;

    public static final String PROFILE_FILE = "profile.json";

    public void prepareNewGame(GameScreen gameScreen) {
        this.gameScreen = gameScreen;
    }

    public void resumeGame() {
        if (gameScreen != null) {
            setScreen(gameScreen);
        }
    }

    public GameScreen getGameScreen() {
        return gameScreen;
    }

    public Profile getProfile() {
        return profile;
    }

    {
        profile.username = "guest";
        profile.password = "guest";
        profile.securityWord = "guest";
        profile.heroName = HeroType.getRandomType().getName();
        profile.heroTexture = HeroType.getRandomType().getTexturePath();
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    @Override
    public void create() {
        instance = this;
        batch = new SpriteBatch();

        GameAssetManager.load(); // optional: load skin/fonts/etc here
        setScreen(new SigninMenu(instance));
    }

    @Override
    public void render() {
        super.render(); // delegates to current screen (e.g., MainMenu)
    }

    @Override
    public void dispose() {

        if (batch != null) {
            batch.dispose();
            batch = null;
        }

        if (getScreen() != null) {
            getScreen().dispose();
            setScreen(null); // remove reference to avoid leaks
        }

        saveProfileToJson();

        Gdx.app.exit(); // optional
    }


    public static Main getInstance() {
        return instance;
    }

    public static SpriteBatch getBatch() {
        return batch;
    }


    private void saveProfileToJson() {
        try {
            String fileName = profile.username + ".json";
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            String json = gson.toJson(profile);
            Gdx.files.local(fileName).writeString(json, false);
            Gdx.app.log("Profile", "Saved to " + fileName);
        } catch (Exception e) {
            Gdx.app.error("Profile", "Failed to save profile to JSON", e);
        }
    }

}
