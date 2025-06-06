package com.UntillDawn.View;

import com.UntillDawn.Controllers.ScoreboardController;
import com.UntillDawn.Main;
import com.UntillDawn.Models.Profile;
import com.UntillDawn.Models.GameAssetManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Scoreboard implements Screen {
    private final Stage stage;
    private final Skin skin;
    private final Main game;
    private final ScoreboardController controller = new ScoreboardController();
    private TextButton backButton;

    public Scoreboard(Main game) {
        this.game = game;

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        skin = GameAssetManager.skin;

        Table rootTable = new Table();
        rootTable.setFillParent(true);
        stage.addActor(rootTable);

        ScrollPane scrollPane = new ScrollPane(createScoreList(), skin);
        scrollPane.setFadeScrollBars(false);
        scrollPane.setScrollingDisabled(true, false);

        backButton = new TextButton("Back", skin);
        backButton.addListener(event -> {
            if (event.toString().equals("touchUp")) {
                // Return to previous screen, update this if using a screen manager
                // Example fallback:
                Gdx.app.exit(); // Replace with proper screen navigation
            }
            return true;
        });

        rootTable.top().pad(20);
        rootTable.add(new Label("Scoreboard", skin, "title")).row();
        rootTable.add(scrollPane).width(400).height(300).padTop(20).row();
        rootTable.add(backButton).padTop(20);
    }

    private Table createScoreList() {
        Table listTable = new Table(skin);
        Gson gson = new Gson();

        FileHandle profileDir = Gdx.files.local("profiles/");
        if (!profileDir.exists() || !profileDir.isDirectory()) {
            listTable.add(new Label("No profiles found.", skin));
            return listTable;
        }

        FileHandle[] files = profileDir.list(".json");
        List<Profile> profiles = new ArrayList<>();
        for (FileHandle file : files) {
            try {
                Profile profile = gson.fromJson(file.readString(), Profile.class);
                profiles.add(profile);
            } catch (Exception e) {
                // Skip corrupted or unreadable files
            }
        }

        profiles.sort(Comparator.comparingInt(p -> -p.score));

        for (Profile profile : profiles) {
            String display = profile.username + " - Score: " + profile.score;
            listTable.add(new Label(display, skin)).left().pad(5).row();
        }

        return listTable;
    }

    @Override
    public void show() {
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
