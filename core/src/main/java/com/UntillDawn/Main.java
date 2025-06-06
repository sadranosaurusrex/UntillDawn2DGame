package com.UntillDawn;

import com.UntillDawn.Models.Enums.HeroType;
import com.UntillDawn.Models.GameAssetManager;
import com.UntillDawn.Models.Profile;
import com.UntillDawn.View.MainMenu;
import com.UntillDawn.View.SigninMenu;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Main extends Game {
    private Profile profile = new Profile();
    private static Main instance;
    private static SpriteBatch batch;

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
        batch.dispose();
        if (getScreen() != null) getScreen().dispose();
        GameAssetManager.dispose(); // optional if you load assets
    }

    public static Main getInstance() {
        return instance;
    }

    public static SpriteBatch getBatch() {
        return batch;
    }
}
