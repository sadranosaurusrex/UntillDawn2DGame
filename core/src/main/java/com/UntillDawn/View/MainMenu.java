package com.UntillDawn.View;

import com.UntillDawn.Controllers.MainMenuController;
import com.UntillDawn.Models.GameAssetManager;
import com.UntillDawn.Main;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class MainMenu implements Screen {
    private final Main game;
    private Stage stage;
    private Skin skin;
    private final MainMenuController controller;

    public MainMenu(Main game) {
        this.game = game;
        this.controller = new MainMenuController();
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

//        if (GameAssetManager.skin != null) {
        skin = new Skin(Gdx.files.internal("skins/pixthulhu/skin/pixthulhu-ui.json")); // assume skin is loaded globally and not null
//        }

        Table table = new Table(skin);
        table.setFillParent(true);
        table.center();

        TextButton playButton = new TextButton("Play", skin);
        TextButton settingsButton = new TextButton("Settings", skin);
        TextButton exitButton = new TextButton("Exit", skin);

        // Register listeners via controller
        controller.registerPlayButton(playButton, game);
        controller.registerSettingsButton(settingsButton, game);
        controller.registerExitButton(exitButton);

        table.add(playButton).pad(10).row();
        table.add(settingsButton).pad(10).row();
        table.add(exitButton).pad(10).row();

        stage.addActor(table);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act(delta);
        stage.draw();

        controller.checkKeyboardInput(game);
    }

    @Override public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override public void dispose() {
        stage.dispose();
        skin.dispose();
        // Do not dispose skin if it's reused across screens
    }
}
