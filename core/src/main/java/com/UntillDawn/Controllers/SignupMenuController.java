package com.UntillDawn.Controllers;

import com.UntillDawn.Main;
import com.UntillDawn.Models.Enums.HeroType;
import com.UntillDawn.Models.Profile;
import com.UntillDawn.View.PreGameMenu;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;

public class SignupMenuController extends Controller {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private static final String PROFILE_DIR = "profiles/";

    public void registerLoginButton(TextButton registerButton, TextField usernameField, TextField passwordField, TextField securityWordField, Label messageLabel, Main game) {
        registerButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                String username = usernameField.getText().trim();
                String password = passwordField.getText();
                String securityWord = securityWordField.getText().trim();

                if (username.isEmpty() || password.isEmpty() || securityWord.isEmpty()) {
                    messageLabel.setText("All fields are required.");
                    return;
                }

                if (!isValidPassword(password)) {
                    messageLabel.setText("Password must be at least 8 chars, include upper case, number, special char.");
                    return;
                }

                FileHandle profileFile = Gdx.files.local(PROFILE_DIR + username + ".json");
                if (profileFile.exists()) {
                    messageLabel.setText("Username already exists.");
                    return;
                }

                HeroType hero = HeroType.getRandomType();
                Profile profile = new Profile(username, password, securityWord, hero);
                if (!Gdx.files.local(PROFILE_DIR).exists()) {
                    Gdx.files.local(PROFILE_DIR).file().mkdirs();
                }
                profileFile.writeString(gson.toJson(profile), false);

                game.setScreen(new PreGameMenu(game));
            }
        });
    }

    private boolean isValidPassword(String password) {
        return password.length() >= 8 &&
            password.matches(".*[A-Z].*") &&
            password.matches(".*[0-9].*") &&
            password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*");
    }

    public void registerSignupButton(TextButton signupButton, Main game) {}

    public void registerBackButton(TextButton backButton, Main game) {
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new com.UntillDawn.View.SigninMenu(game));
            }
        });
    }

    public void registerGuestLoginButton(TextButton guestButton, Main game) {
        guestButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new PreGameMenu(game));
            }
        });
    }
}
