package com.UntillDawn.Models;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Rectangle;

import java.util.List;

public class Hero extends LivingBeings {

    private final float screenWidth = 800;
    private final float screenHeight = 480;
    private List<Enemy> enemies;

    public Hero(String texturePath, float x, float y) {
        super(texturePath, x, y, 200);
    }

    public Hero(String texturePath, float x, float y, float speed) {
        super(texturePath, x, y, speed);
    }

    public void setEnemies(List<Enemy> enemies) {
        this.enemies = enemies;
    }

    @Override
    public void update(float delta) {
        float dx = 0, dy = 0;

        if (Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.LEFT)) dx -= 1;
        if (Gdx.input.isKeyPressed(Input.Keys.D) || Gdx.input.isKeyPressed(Input.Keys.RIGHT)) dx += 1;
        if (Gdx.input.isKeyPressed(Input.Keys.W) || Gdx.input.isKeyPressed(Input.Keys.UP)) dy += 1;
        if (Gdx.input.isKeyPressed(Input.Keys.S) || Gdx.input.isKeyPressed(Input.Keys.DOWN)) dy -= 1;

        float length = (float) Math.sqrt(dx * dx + dy * dy);
        if (length > 0) {
            dx /= length;
            dy /= length;
        }

        float newX = x + dx * speed * delta;
        float newY = y + dy * speed * delta;

        Rectangle newBounds = new Rectangle(newX, newY, width, height);

        boolean collision = false;
        float totalEnemySpeed = 0f;

        for (Enemy enemy : enemies) {
            if (newBounds.overlaps(enemy.getBounds())) {
                totalEnemySpeed += enemy.getSpeed();
                collision = true;
            }
        }

        if (!collision) {
            x = newX;
            y = newY;
        } else {
            float pushFactor = (speed - totalEnemySpeed) * delta;
            for (Enemy enemy : enemies) {
                if (newBounds.overlaps(enemy.getBounds())) {
                    float ex = enemy.getX() + dx * pushFactor;
                    float ey = enemy.getY() + dy * pushFactor;
                    enemy.setX(Math.max(0, Math.min(ex, screenWidth - enemy.width)));
                    enemy.setY(Math.max(0, Math.min(ey, screenHeight - enemy.height)));
                }
            }
        }

        x = Math.max(0, Math.min(x, screenWidth - width));
        y = Math.max(0, Math.min(y, screenHeight - height));
    }
}
