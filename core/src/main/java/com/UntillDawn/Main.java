package com.UntillDawn;

import com.UntillDawn.Models.GameAssetManager;
import com.UntillDawn.View.MainMenu;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Main extends Game {
    private static Main instance;
    private static SpriteBatch batch;

    @Override
    public void create() {
        instance = this;
        batch = new SpriteBatch();

        GameAssetManager.load(); // optional: load skin/fonts/etc here
        setScreen(new MainMenu(this));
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
