package com.UntillDawn.Controllers;

import com.UntillDawn.Main;
import com.UntillDawn.View.MainMenu;
import com.UntillDawn.View.PreGameMenu;
import com.UntillDawn.View.SignupMenu;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class SigninMenuController extends Controller {
    public void registerSignupButton(TextButton SignupButton, Main game) {
        SignupButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new SignupMenu(game)); // ← this line
            }
        });

    }

    public void registerLoginButton(TextButton registerButton, TextField usernameField, TextField passwordField, TextField securityAnswerField, Label messageLabel, Main game) {
        registerButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new PreGameMenu(game)); // ← this line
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

    public void registerBackButton(TextButton backButton, Main game) {
    }

    public void registerRecoverPasswordButton(TextButton recoverPasswordButton, TextField usernameField, TextField securityAnswerField, Label messageLabel) {

    }
}
