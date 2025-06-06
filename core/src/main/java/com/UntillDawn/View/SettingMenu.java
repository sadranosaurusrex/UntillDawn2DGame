package com.UntillDawn.View;

import com.UntillDawn.Controllers.SettingMenuController;
import com.UntillDawn.Main;
import com.UntillDawn.Models.GameAssetManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class SettingMenu implements Screen {
    private final Main game;
    private Stage stage;
    private Skin skin;
    private SettingMenuController controller;

    public SettingMenu(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        GameAssetManager.load(); // Assumes skin is loaded here
        skin = GameAssetManager.skin;

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        controller = new SettingMenuController();

        // UI widgets
        Slider musicVolumeSlider = new Slider(0, 100, 1, false, skin);
        Label musicVolumeLabel = new Label("Music Volume", skin);

        SelectBox<String> trackSelector = new SelectBox<>(skin);
        trackSelector.setItems("Track 1", "Track 2", "Track 3");

        CheckBox sfxToggle = new CheckBox("Enable SFX", skin);
        CheckBox autoReloadToggle = new CheckBox("Auto Reload", skin);
        CheckBox grayscaleToggle = new CheckBox("Grayscale Mode", skin);

        TextButton backButton = new TextButton("Back", skin);
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new MainMenu(game));
            }
        });


        // Layout structure
        Table settingsTable = new Table(skin);
        settingsTable.defaults().pad(10).left().fillX();

        settingsTable.add(musicVolumeLabel).colspan(2).row();
        settingsTable.add(musicVolumeSlider).colspan(2).row();

        settingsTable.add(new Label("Music Track", skin)).colspan(2).row();
        settingsTable.add(trackSelector).colspan(2).row();

        settingsTable.add(sfxToggle).colspan(2).row();
        settingsTable.add(autoReloadToggle).colspan(2).row();
        settingsTable.add(grayscaleToggle).colspan(2).row();
        settingsTable.add(backButton).colspan(2).center().padTop(20);

        root.add(settingsTable).center();

        // Logic binding
        controller.bind(
            musicVolumeSlider,
            trackSelector,
            sfxToggle,
            autoReloadToggle,
            grayscaleToggle
        );
        controller.registerBackButton(backButton, game);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act(delta);
        stage.draw();
    }

    @Override public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override public void dispose() {
        stage.dispose();
    }
}
