package com.UntillDawn.View;

import com.UntillDawn.Controllers.SigninMenuController;
import com.UntillDawn.Controllers.SignupMenuController;
import com.UntillDawn.Main;
import com.UntillDawn.Models.GameAssetManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class SignupMenu implements Screen {
    private final Main game;
    private Stage stage;
    private Skin skin;
    private final SignupMenuController controller;

    public SignupMenu(Main game) {
        this.game = game;
        this.controller = new SignupMenuController();
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        skin = GameAssetManager.skin;

        Table table = new Table(skin);
        table.setFillParent(true);
        table.center();

        // Input Fields
        TextField usernameField = new TextField("", skin);
        usernameField.setMessageText("Enter Username");

        TextField passwordField = new TextField("", skin);
        passwordField.setPasswordCharacter('*');
        passwordField.setPasswordMode(true);
        passwordField.setMessageText("Enter Password");

        TextField securityAnswerField = new TextField("", skin);
        securityAnswerField.setMessageText("Your favorite color?");

        // Buttons
        TextButton loginButton = new TextButton("Login", skin);
        TextButton registerButton = new TextButton("Register", skin);
        TextButton guestLoginButton = new TextButton("Continue as Guest", skin);
        TextButton exitButton = new TextButton("Exit", skin);

        // Messages / Warnings
        Label messageLabel = new Label("", skin);

        // Register handlers
        controller.registerLoginButton(registerButton, usernameField,
            passwordField, securityAnswerField, messageLabel, game
        );
        controller.registerSignupButton(registerButton, game);
        controller.registerGuestLoginButton(guestLoginButton, game);
        controller.registerBackButton(exitButton, game);

        // Layout
        table.add(new Label("Sign Up", skin, "title")).padBottom(20).row();
        table.add(usernameField).width(300).pad(10).row();
        table.add(passwordField).width(300).pad(10).row();
        table.add(securityAnswerField).width(300).pad(10).row();
        table.add(loginButton).pad(10).row();
        table.add(registerButton).pad(10).row();
        table.add(guestLoginButton).pad(10).row();
        table.add(exitButton).pad(10).row();
        table.add(messageLabel).padTop(20).row();

        stage.addActor(table);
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
