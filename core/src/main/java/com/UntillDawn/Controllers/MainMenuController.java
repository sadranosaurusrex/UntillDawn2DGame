package com.UntillDawn.Controllers;

import com.UntillDawn.Main;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class MainMenuController {

    public void registerPlayButton(TextButton playButton, Main game) {
        playButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {

//                game.setScreen(new GameScreen(game));
            }
        });
    }

    public void registerSettingsButton(TextButton settingsButton, Main game) {
        settingsButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
//                game.setScreen(new SettingsMenu(game));
            }
        });
    }

    public void registerExitButton(TextButton exitButton) {
        exitButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                Gdx.app.exit();
            }
        });
    }

    public void checkKeyboardInput(Main game) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
//            game.setScreen(new GameScreen(game));
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            Gdx.app.exit();
        }
    }
}
