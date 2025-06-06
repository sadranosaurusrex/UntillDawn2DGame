package com.UntillDawn.View;

import com.UntillDawn.Controllers.PreGameMenuController;
import com.UntillDawn.Main;
import com.UntillDawn.Models.GameAssetManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class PreGameMenu implements Screen {
    private final Main game;
    private Stage stage;
    private Skin skin;
    private final PreGameMenuController controller;

    public PreGameMenu(Main game) {
        this.game = game;
        this.controller = new PreGameMenuController();
    }

    @Override
    public void show() {
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        skin = GameAssetManager.skin;

        Table table = new Table(skin);
        table.setFillParent(true);
        table.center().pad(10);

        // Toggle buttons for pre-game options
        CheckBox heroSelection = new CheckBox(" Hero Selection\nAllow selecting a hero before starting the game", skin);
        CheckBox weaponSelection = new CheckBox(" Weapon Selection\nAllow selecting a weapon before starting the game", skin);
        CheckBox gameDurationSelection = new CheckBox(" Game Duration Selection\nAllow selecting game duration (2/5/10/20 minutes)", skin);

        // Start game button
        TextButton startGameButton = new TextButton("Start Game\nStart game with selected settings", skin);

        // Register listeners
        controller.registerHeroSelection(heroSelection);
        controller.registerWeaponSelection(weaponSelection);
        controller.registerGameDurationSelection(gameDurationSelection);
        controller.registerStartGameButton(startGameButton, game);

        // Layout
        table.add(heroSelection).pad(15).row();
        table.add(weaponSelection).pad(15).row();
        table.add(gameDurationSelection).pad(15).row();
        table.add(startGameButton).pad(30).row();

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
