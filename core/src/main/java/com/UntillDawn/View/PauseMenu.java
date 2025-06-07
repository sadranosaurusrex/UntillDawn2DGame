package com.UntillDawn.View;

import com.UntillDawn.Controllers.AbilityTracker;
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

public class PauseMenu implements Screen {
    private final Main game;
    private Stage stage;
    private Skin skin;

    public PauseMenu(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        skin = GameAssetManager.skin;

        Table table = new Table(skin);
        table.setFillParent(true);
        table.center();

        Label pauseLabel = new Label("Pause Menu", skin);
        TextButton resumeButton = new TextButton("Resume Game", skin);
        TextButton cheatButton = new TextButton("Cheat Codes", skin);
        TextButton abilityButton = new TextButton("View Abilities", skin);
        TextButton giveUpButton = new TextButton("Give Up", skin);

        resumeButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                game.resumeGame(); // assumes you're caching/resuming GameScreen
            }
        });

        cheatButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new HintMenu(game));
            }
        });

        abilityButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new AbilityDisplayScreen(game));
            }
        });

        giveUpButton.addListener(new ClickListener() {
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new MainMenu(game));
//                game.prepareNewGame(null);
            }
        });

        table.add(pauseLabel).padBottom(20).row();
        table.add(resumeButton).pad(10).row();
        table.add(cheatButton).pad(10).row();
        table.add(abilityButton).pad(10).row();
        table.add(giveUpButton).pad(10).row();

        stage.addActor(table);
    }

    @Override public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0.1f, 1);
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
