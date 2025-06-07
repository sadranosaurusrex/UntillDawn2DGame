package com.UntillDawn.View;

import com.UntillDawn.Controllers.SigninMenuController;
import com.UntillDawn.Main;
import com.UntillDawn.Models.GameAssetManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class SigninMenu implements Screen {
    private final Main game;
    private Stage stage;
    private Skin skin;
    private final SigninMenuController controller;

    public SigninMenu(Main game) {
        this.game = game;
        this.controller = new SigninMenuController();
    }

    @Override
    public void show() {
        if (GameAssetManager.skin == null) {
            GameAssetManager.load(); // Ensure skin is loaded
        }

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        skin = GameAssetManager.skin;

        Table table = new Table(skin);
        table.setFillParent(true);
        table.center();

        TextField usernameField = new TextField("", skin);
        usernameField.setMessageText("Enter Username");

        TextField passwordField = new TextField("", skin);
        passwordField.setPasswordCharacter('*');
        passwordField.setPasswordMode(true);
        passwordField.setMessageText("Enter Password");

        TextField securityAnswerField = new TextField("", skin);
        securityAnswerField.setMessageText("Your favorite color?");

        TextButton loginButton = new TextButton("Login", skin);
        TextButton registerButton = new TextButton("Register", skin);
        TextButton recoverPasswordButton = new TextButton("Recover Password", skin);
        TextButton changePasswordButton = new TextButton("Change Password", skin);
        TextButton guestLoginButton = new TextButton("Continue as Guest", skin);
        TextButton exitButton = new TextButton("Exit", skin);

        Label messageLabel = new Label("", skin);
        messageLabel.setColor(Color.RED);

        controller.registerLoginButton(
            loginButton, usernameField, passwordField, securityAnswerField, messageLabel, game
        );

        controller.registerSignupButton(registerButton, game);
        controller.registerRecoverPasswordButton(recoverPasswordButton, usernameField, securityAnswerField, messageLabel);
        controller.registerGuestLoginButton(guestLoginButton, game);
        controller.registerExitButton(exitButton, game);
        controller.registerChangePasswordButton(changePasswordButton, game);

        table.add(new Label("Sign In", skin, "title")).padBottom(20).row();
        table.add(usernameField).width(300).pad(10).row();
        table.add(passwordField).width(300).pad(10).row();
        table.add(securityAnswerField).width(300).pad(10).row();
        table.add(loginButton).pad(10).row();
        table.add(registerButton).pad(10).row();
        table.add(recoverPasswordButton).pad(10).row();
        table.add(changePasswordButton).pad(10).row();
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

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        stage.dispose();
    }
}
