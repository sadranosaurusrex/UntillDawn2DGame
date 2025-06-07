package com.UntillDawn.Controllers;

import com.UntillDawn.Main;
import com.UntillDawn.View.GameScreen;
import com.UntillDawn.View.GameplayScreen; // replace with your real gameplay screen
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;

public class PreGameMenuController {
    private boolean heroSelectionEnabled = false;
    private boolean weaponSelectionEnabled = false;
    private boolean gameDurationSelectionEnabled = false;

    public void registerHeroSelection(CheckBox checkBox) {
        checkBox.setChecked(false);
        checkBox.addListener(event -> {
            heroSelectionEnabled = checkBox.isChecked();
            return false;
        });
    }

    public void registerWeaponSelection(CheckBox checkBox) {
        checkBox.setChecked(false);
        checkBox.addListener(event -> {
            weaponSelectionEnabled = checkBox.isChecked();
            return false;
        });
    }

    public void registerGameDurationSelection(CheckBox checkBox) {
        checkBox.setChecked(false);
        checkBox.addListener(event -> {
            gameDurationSelectionEnabled = checkBox.isChecked();
            return false;
        });
    }

    public void registerStartGameButton(TextButton startButton, Main game) {
        startButton.addListener(event -> {
            if (!startButton.isPressed()) return false;

            // Handle game setting storage here, e.g., to GameSettings singleton
            System.out.println("Start Game clicked with settings:");
            System.out.println("Hero Selection: " + heroSelectionEnabled);
            System.out.println("Weapon Selection: " + weaponSelectionEnabled);
            System.out.println("Duration Selection: " + gameDurationSelectionEnabled);

            // Proceed to next screen
            game.prepareNewGame(new GameScreen(game));
            game.setScreen(game.getGameScreen()); // replace with your actual screen class
            return false;
        });
    }
}
