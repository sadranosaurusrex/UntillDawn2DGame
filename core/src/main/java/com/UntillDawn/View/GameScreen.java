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
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Vector3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GameScreen implements Screen {
    private final List<Bullet> bullets = new ArrayList<>();
    private final float bulletSpeed = 500f;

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
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            game.setScreen(new PauseMenu(game));
            return;
        }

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
        for (Bullet bullet : bullets) {
            bullet.render(batch);
        }
        batch.end();
    }

    private void update(float delta) {
        roundTime += delta;
        spawnTimer += delta;

        hero.update(delta);

        if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            float spawnX = hero.getX() + hero.width / 2f - 8;
            float spawnY = hero.getY() + hero.height / 2f - 8;

            Vector3 mouseScreen = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(mouseScreen); // Convert to world coordinates

            bullets.add(new Bullet("images/OIP.jpg", spawnX, spawnY, bulletSpeed, mouseScreen.x, mouseScreen.y));
        }

        // Update bullets and check for collision
        Iterator<Bullet> bulletIter = bullets.iterator();
        while (bulletIter.hasNext()) {
            Bullet bullet = bulletIter.next();
            bullet.update(delta);

            if (bullet.isOutOfBounds(800, 480)) {
                bulletIter.remove();
                continue;
            }

            Iterator<Enemy> enemyIter = enemies.iterator();
            while (enemyIter.hasNext()) {
                Enemy enemy = enemyIter.next();
                if (bullet.getBounds().overlaps(enemy.getBounds())) {
                    enemyIter.remove();
                    bulletIter.remove();
                    game.getProfile().score += 3;
                    break;
                }
            }
        }

        // Spawn enemies
        if (spawnTimer >= spawnInterval && roundTime < maxRoundTime) {
            spawnTimer = 0f;
            spawnEnemies();
        }

        // Update enemies
        for (Enemy enemy : enemies) {
            enemy.update(delta);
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

        hero.setEnemies(enemies);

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
        for (Bullet bullet : bullets) {
            bullet.dispose();
        }
    }
}
