package com.UntillDawn.View;

import com.UntillDawn.Controllers.ChangePasswordController;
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

public class ChangePasswordScreen implements Screen {
    private final Main game;
    private Stage stage;
    private Skin skin;
    private final ChangePasswordController controller;

    public ChangePasswordScreen(Main game) {
        this.game = game;
        this.controller = new ChangePasswordController();
    }

    @Override
    public void show() {
        if (GameAssetManager.skin == null) {
            GameAssetManager.load();
        }

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        skin = GameAssetManager.skin;

        Table table = new Table(skin);
        table.setFillParent(true);
        table.center();

        TextField usernameField = new TextField("", skin);
        usernameField.setMessageText("Enter Username");

        TextField securityWordField = new TextField("", skin);
        securityWordField.setMessageText("Security Word");

        TextField newPasswordField = new TextField("", skin);
        newPasswordField.setPasswordMode(true);
        newPasswordField.setPasswordCharacter('*');
        newPasswordField.setMessageText("New Password");

        TextButton changePasswordButton = new TextButton("Change Password", skin);
        TextButton backButton = new TextButton("Back", skin);
        Label messageLabel = new Label("", skin);

        // Register controller logic
        controller.registerChangePasswordButton(changePasswordButton, usernameField, securityWordField, newPasswordField, messageLabel);
        controller.registeBackButton(backButton, game);

        // Back button logic
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new SigninMenu(game));
            }
        });

        // Add all elements to the table
        table.add(new Label("Reset Password", skin, "title")).padBottom(20).row();
        table.add(usernameField).width(300).pad(10).row();
        table.add(securityWordField).width(300).pad(10).row();
        table.add(newPasswordField).width(300).pad(10).row();
        table.add(changePasswordButton).pad(10).row();
        table.add(backButton).pad(10).row(); // Back button here
        table.add(messageLabel).padTop(20).row();

        stage.addActor(table);
    }

    @Override public void render(float delta) {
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
