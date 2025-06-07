package com.UntillDawn.Models;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Rectangle;

public class Bullet extends LivingBeings {
    private final Vector2 direction;

    public Bullet(String texturePath, float x, float y, float speed, float targetX, float targetY) {
        super(texturePath, x, y, speed);
        this.width = 16;
        this.height = 16;

        Vector2 start = new Vector2(x, y);
        Vector2 target = new Vector2(targetX, targetY);
        this.direction = target.sub(start).nor();
    }

    @Override
    public void update(float delta) {
        x += direction.x * speed * delta;
        y += direction.y * speed * delta;
    }

    public boolean isOutOfBounds(float screenWidth, float screenHeight) {
        return x < -width || x > screenWidth || y < -height || y > screenHeight;
    }

    public Rectangle getBoundingRectangle() {
        return new Rectangle(x, y, width, height);
    }
}
