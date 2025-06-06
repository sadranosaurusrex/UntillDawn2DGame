package com.UntillDawn.Controllers;

import com.UntillDawn.Main;
import com.UntillDawn.Models.Profile;
import com.UntillDawn.View.PreGameMenu;
import com.UntillDawn.View.SigninMenu;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class ChangePasswordController extends Controller {
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private static final String PROFILE_DIR = "profiles/";

    public void registerChangePasswordButton(TextButton changeButton, TextField usernameField, TextField securityField, TextField newPasswordField, Label messageLabel) {
        changeButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                String username = usernameField.getText().trim();
                String securityWord = securityField.getText().trim().toLowerCase();
                String newPassword = newPasswordField.getText();

                if (username.isEmpty() || securityWord.isEmpty() || newPassword.isEmpty()) {
                    messageLabel.setText("All fields are required.");
                    return;
                }

                if (!isValidPassword(newPassword)) {
                    messageLabel.setText("Password must be at least 8 chars, include upper case, number, special char.");
                    return;
                }

                FileHandle profileFile = Gdx.files.local(PROFILE_DIR + username + ".json");
                if (!profileFile.exists()) {
                    messageLabel.setText("User not found.");
                    return;
                }

                Profile profile = gson.fromJson(profileFile.readString(), Profile.class);
                if (!profile.securityWord.equalsIgnoreCase(securityWord)) {
                    messageLabel.setText("Incorrect security word.");
                    return;
                }

                profile.password = newPassword;
                profileFile.writeString(gson.toJson(profile), false);
                messageLabel.setText("Password successfully changed.");
            }
        });
    }

    private boolean isValidPassword(String password) {
        return password.length() >= 8 &&
            password.matches(".*[A-Z].*") &&
            password.matches(".*[0-9].*") &&
            password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*");
    }

    public void registeBackButton(TextButton backButton, Main game) {
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new SigninMenu(game));
            }
        });
    }
}
