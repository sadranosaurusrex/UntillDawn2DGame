package com.UntillDawn.Models;

import com.UntillDawn.Models.Enums.EnemyType;
import com.badlogic.gdx.math.Rectangle;

import java.util.List;

public class Enemy extends LivingBeings {

    private Hero hero;
    private List<Enemy> otherEnemies;
    private final float screenWidth = 800;
    private final float screenHeight = 480;

    public Enemy(EnemyType type, float x, float y, float speed) {
        super(type.getTexturePath(), x, y, speed);
    }

    public void setHero(Hero hero) {
        this.hero = hero;
    }

    public void setOtherEnemies(List<Enemy> others) {
        this.otherEnemies = others;
    }

    @Override
    public void update(float delta) {
        if (hero == null) return;

        float dx = hero.getX() - x;
        float dy = hero.getY() - y;

        float length = (float) Math.sqrt(dx * dx + dy * dy);
        if (length > 0) {
            dx /= length;
            dy /= length;

            float newX = x + dx * speed * delta;
            float newY = y + dy * speed * delta;

            Rectangle newBounds = new Rectangle(newX, newY, width, height);

            if (!newBounds.overlaps(hero.getBounds())) {
                x = Math.max(0, Math.min(newX, screenWidth - width));
                y = Math.max(0, Math.min(newY, screenHeight - height));
            }
        }
    }
}
