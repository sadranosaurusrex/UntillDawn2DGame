package com.UntillDawn.View;

import com.UntillDawn.Controllers.ProfileMenuController;
import com.UntillDawn.Main;
import com.UntillDawn.Models.GameAssetManager;
import com.UntillDawn.Models.Profile;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class ProfileMenu implements Screen {

    private final Main game;
    private Stage stage;
    private Skin skin;
    private final ProfileMenuController controller;

    public ProfileMenu(Main game) {
        this.game = game;
        this.controller = new ProfileMenuController();
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        skin = GameAssetManager.skin;
        Profile profile = Main.getInstance().getProfile();

        Table table = new Table(skin);
        table.setFillParent(true);
        table.center();

        Label titleLabel = new Label("Your Profile", skin, "title");
        Label usernameLabel = new Label("Username: " + profile.username, skin);
        Label heroNameLabel = new Label("Hero: " + profile.heroName, skin);

        Texture heroTexture = new Texture(Gdx.files.internal(profile.heroTexture));
        Image heroImage = new Image(heroTexture);
        heroImage.setSize(128, 128);

        TextButton backButton = new TextButton("Back", skin);
        controller.registerBackButton(backButton, game);

        table.add(titleLabel).padBottom(30).row();
        table.add(heroImage).size(128).padBottom(20).row();
        table.add(usernameLabel).pad(10).row();
        table.add(heroNameLabel).pad(10).row();
        table.add(backButton).padTop(40).row();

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
