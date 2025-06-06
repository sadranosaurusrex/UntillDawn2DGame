package com.UntillDawn.Controllers;

import com.UntillDawn.Main;
import com.UntillDawn.View.MainMenu;
import com.UntillDawn.View.SettingMenu;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class SettingMenuController extends Controller {

    public void bind(
        Slider musicVolumeSlider,
        SelectBox<String> trackSelector,
        CheckBox sfxToggle,
        CheckBox autoReloadToggle,
        CheckBox grayscaleToggle
    ) {
        musicVolumeSlider.addListener(event -> {
            if (!(event instanceof InputEvent)) return false;
            float volume = musicVolumeSlider.getValue() / 100f;
            applyMusicVolume(volume);
            return false;
        });

        trackSelector.addListener(event -> {
            if (!(event instanceof InputEvent)) return false;
            String selected = trackSelector.getSelected();
            changeMusicTrack(selected);
            return false;
        });

        sfxToggle.addListener(event -> {
            if (!(event instanceof InputEvent)) return false;
            toggleSFX(sfxToggle.isChecked());
            return false;
        });

        autoReloadToggle.addListener(event -> {
            if (!(event instanceof InputEvent)) return false;
            setAutoReload(autoReloadToggle.isChecked());
            return false;
        });

        grayscaleToggle.addListener(event -> {
            if (!(event instanceof InputEvent)) return false;
            toggleGrayscale(grayscaleToggle.isChecked());
            return false;
        });
    }

    private void applyMusicVolume(float volume) {
        // Assumes an audio system exists
        System.out.println("Set music volume to: " + volume);
        // e.g., AudioManager.setMusicVolume(volume);
    }

    private void changeMusicTrack(String trackName) {
        System.out.println("Switching to: " + trackName);
        // e.g., AudioManager.playTrack(trackName);
    }

    private void toggleSFX(boolean enabled) {
        System.out.println("SFX " + (enabled ? "enabled" : "disabled"));
        // e.g., AudioManager.setSfxEnabled(enabled);
    }

    private void setAutoReload(boolean enabled) {
        System.out.println("Auto Reload " + (enabled ? "enabled" : "disabled"));
        // GameSettings.setAutoReload(enabled);
    }

    private void toggleGrayscale(boolean enabled) {
        System.out.println("Grayscale mode " + (enabled ? "on" : "off"));
        // VisualSettings.setGrayscale(enabled);
    }

    public void registerBackButton(TextButton backButton, Main game) {
        backButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new MainMenu(game));
            }
        });
    }
}
