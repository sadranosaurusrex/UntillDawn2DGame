package com.UntillDawn.Controllers;

import com.UntillDawn.Main;
import com.UntillDawn.View.*;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class MainMenuController extends Controller {

    public void registerPlayButton(TextButton playButton, Main game) {
        playButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new PreGameMenu(game));
            }
        });
    }

    public void registerSettingsButton(TextButton settingsButton, Main game) {
        settingsButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new SettingMenu(game));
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

    public void registerProfileButton(TextButton profileButton, Main game) {
        profileButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new ProfileMenu(game));
            }
        });
    }

    public void registerScoreboardButton(TextButton scoreboardButton, Main game) {
        scoreboardButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new Scoreboard(game));
            }
        });
    }

    public void registerHintButton(TextButton hintButton, Main game) {
        hintButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new HintMenu(game));
            }
        });
    }

    public void registerContinueButton(TextButton continueButton, Main game) {
        continueButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                if (game.getGameScreen() == null) {
                    game.prepareNewGame(new GameScreen(game));
                }
                game.setScreen(game.getGameScreen());
            }
        });
    }

    public void registerLogoutButton(TextButton logoutButton, Main game) {
        logoutButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new SigninMenu(game));
            }
        });
    }
}
