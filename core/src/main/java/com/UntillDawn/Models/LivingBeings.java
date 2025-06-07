package com.UntillDawn.Models;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public abstract class LivingBeings {
    protected Texture texture;
    protected float x, y;
    protected float speed;
    protected String imagePath;
    public float width = 64;
    public float height = 64;

    public LivingBeings(String imagePath, float x, float y, float speed) {
        this.imagePath = imagePath;
        this.texture = new Texture(imagePath);
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    public abstract void update(float delta);

    public void render(SpriteBatch batch) {
        batch.draw(texture, x, y, width, height);
    }

    public void dispose() {
        texture.dispose();
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public void setSize(float width, float height) {
        this.width = width;
        this.height = height;
    }

    public float getY() { return y; }
    public float getX() { return x; }
    public void setY(float y) { this.y = y; }
    public void setX(float x) { this.x = x; }

    public float getSpeed() { return speed; }
    public void setSpeed(float speed) { this.speed = speed; }

    public Texture getTexture() { return texture; }
    public void setTexture(Texture texture) { this.texture = texture; }
}
