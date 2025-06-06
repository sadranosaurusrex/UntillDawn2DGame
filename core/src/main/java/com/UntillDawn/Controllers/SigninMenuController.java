package com.UntillDawn.Controllers;

import com.UntillDawn.Main;
import com.UntillDawn.Models.Profile;
import com.UntillDawn.View.ChangePasswordScreen;
import com.UntillDawn.View.MainMenu;
import com.UntillDawn.View.PreGameMenu;
import com.UntillDawn.View.SignupMenu;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Json;

public class SigninMenuController extends Controller {

    public void registerLoginButton(
        TextButton loginButton,
        TextField usernameField,
        TextField passwordField,
        TextField securityAnswerField,
        Label messageLabel,
        Main game
    ) {
        loginButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                String username = usernameField.getText().trim();
                String password = passwordField.getText();
                String securityAnswer = securityAnswerField.getText().trim().toLowerCase();

                FileHandle userFile = Gdx.files.local("profiles/" + username + ".json");
                if (!userFile.exists()) {
                    messageLabel.setText("User not found.");
                    return;
                }

                Json json = new Json();
                Profile profile = json.fromJson(Profile.class, userFile);

                if (!profile.password.equals(password)) {
                    messageLabel.setText("Incorrect password.");
                    return;
                }

                if (!profile.securityWord.toLowerCase().equals(securityAnswer)) {
                    messageLabel.setText("Incorrect security word.");
                    return;
                }

                // Proceed to game if login is successful
                game.setScreen(new MainMenu(game));
            }
        });
    }

    public void registerSignupButton(TextButton signupButton, Main game) {
        signupButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new SignupMenu(game));
            }
        });
    }

    public void registerRecoverPasswordButton(
        TextButton recoverPasswordButton,
        TextField usernameField,
        TextField securityAnswerField,
        Label messageLabel
    ) {
        recoverPasswordButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                String username = usernameField.getText().trim();
                String answer = securityAnswerField.getText().trim().toLowerCase();

                FileHandle userFile = Gdx.files.local("profiles/" + username + ".json");
                if (!userFile.exists()) {
                    messageLabel.setText("User not found.");
                    return;
                }

                Json json = new Json();
                Profile profile = json.fromJson(Profile.class, userFile);

                if (!profile.securityWord.toLowerCase().equals(answer)) {
                    messageLabel.setText("Incorrect security word.");
                } else {
                    messageLabel.setText("Your password: " + profile.password);
                }
            }
        });
    }

    public void registerExitButton(TextButton exitButton) {
        exitButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                Gdx.app.exit();
            }
        });
    }

    public void registerChangePasswordButton(TextButton changePasswordButton, Main game) {
        changePasswordButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new ChangePasswordScreen(game));
            }
        });
    }
}
