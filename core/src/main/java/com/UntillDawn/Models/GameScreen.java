package com.UntillDawn.Models;

import com.UntillDawn.Main;
import com.badlogic.gdx.Screen;

// Remove GameScreen or update it:
public abstract class GameScreen implements Screen {
    protected Main game;

    public GameScreen(Main game) {
        this.game = game;
    }

    // Provide empty implementations for pause/resume/hide/dispose if desired
}
