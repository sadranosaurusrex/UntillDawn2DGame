package com.UntillDawn.Controllers;

import com.UntillDawn.Main;
import com.UntillDawn.View.MainMenu;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class Controller {
    public void registerExitButton(TextButton exitButton, Main game) {
        exitButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                game.dispose();
            }
        });
    }

    public void registerGuestLoginButton(TextButton guestLoginButton, Main game) {
        guestLoginButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new MainMenu(game)); // ← this line
            }
        });
    }
}
