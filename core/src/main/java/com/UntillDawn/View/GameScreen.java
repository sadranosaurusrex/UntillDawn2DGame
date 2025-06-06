package com.UntillDawn.View;

import com.UntillDawn.Main;
import com.UntillDawn.Models.*;
import com.UntillDawn.Models.Enums.EnemyType;
import com.UntillDawn.Models.Enums.HeroType;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GameScreen implements Screen {

    private final Main game;
    private SpriteBatch batch;
    private OrthographicCamera camera;

    private Hero hero;
    private final List<Enemy> enemies = new ArrayList<>();

    private float spawnTimer = 0f;
    private float spawnInterval = 3f;
    private float roundTime = 0f;
    private final float maxRoundTime = 60f;
    private int spawnCount = 1;

    public GameScreen(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        batch = new SpriteBatch();

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);

        HeroType heroType = HeroType.getRandomType();
        hero = new Hero(heroType.getTexturePath(), 100, 100);
        hero.setSize(48, 48); // Hero is larger
        hero.setEnemies(enemies);
    }

    @Override
    public void render(float delta) {
        update(delta);

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        hero.render(batch);
        for (Enemy enemy : enemies) {
            enemy.render(batch);
        }
        batch.end();
    }

    private void update(float delta) {
        roundTime += delta;
        spawnTimer += delta;

        hero.update(delta);

        if (spawnTimer >= spawnInterval && roundTime < maxRoundTime) {
            spawnTimer = 0f;
            spawnEnemies();
        }

        for (Enemy enemy : enemies) {
            enemy.update(delta);
        }

        Iterator<Enemy> iter = enemies.iterator();
        while (iter.hasNext()) {
            Enemy enemy = iter.next();
            // Cleanup logic placeholder
        }
    }

    private void spawnEnemies() {
        for (int i = 0; i < spawnCount; i++) {
            EnemyType type = EnemyType.getRandomType();
            float x = (float) (Math.random() * (800 - 36));
            float y = (float) (Math.random() * (480 - 36));
            Enemy enemy = new Enemy(type, x, y, 100);
            enemy.setHero(hero);
            enemy.setSize(36, 36); // Enemy is smaller
            enemy.setOtherEnemies(enemies);
            enemies.add(enemy);
        }

        hero.setEnemies(enemies); // Refresh references

        if (roundTime >= 10 && roundTime % 10 < 0.1f) {
            spawnCount++;
            spawnInterval = Math.max(1f, spawnInterval - 0.2f);
        }
    }

    @Override public void resize(int width, int height) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        batch.dispose();
        hero.dispose();
        for (Enemy enemy : enemies) {
            enemy.dispose();
        }
    }
}
