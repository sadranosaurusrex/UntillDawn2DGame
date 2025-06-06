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

        skin = GameAssetManager.skin;

        Table table = new Table(skin);
        table.setFillParent(true);
        table.center();

        // Create Buttons
        TextButton playButton = new TextButton("Pre-Game Menu", skin);
        TextButton profileButton = new TextButton("Profile", skin);
        TextButton settingsButton = new TextButton("Settings", skin);
        TextButton scoreboardButton = new TextButton("Scoreboard", skin);
        TextButton hintButton = new TextButton("Hint Menu", skin);
        TextButton continueButton = new TextButton("Continue", skin);
        TextButton logoutButton = new TextButton("Logout", skin);


        // Labels for username and score
        Label usernameLabel = new Label("Username: Guest", skin);
        Label scoreLabel = new Label("Score: 0", skin);

        // Optional: user avatar placeholder
        //Image avatar = new Image(skin, "default-avatar"); // requires region in your atlas

        // Register listeners
        controller.registerPlayButton(playButton, game);
        controller.registerSettingsButton(settingsButton, game);
        controller.registerLogoutButton(logoutButton, game);
        controller.registerProfileButton(profileButton, game);
        controller.registerScoreboardButton(scoreboardButton, game);
        controller.registerHintButton(hintButton, game);
        controller.registerContinueButton(continueButton, game);

        // Layout
        //table.add(avatar).pad(10).row(); // avatar
        table.add(usernameLabel).pad(5).row(); // username
        table.add(scoreLabel).pad(5).row(); // score
        table.add(playButton).pad(10).row();
        table.add(continueButton).pad(10).row();
        table.add(profileButton).pad(10).row();
        table.add(settingsButton).pad(10).row();
        table.add(scoreboardButton).pad(10).row();
        table.add(hintButton).pad(10).row();
        table.add(logoutButton).pad(10).row();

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
        // Don’t dispose skin here if it’s shared
    }
}
