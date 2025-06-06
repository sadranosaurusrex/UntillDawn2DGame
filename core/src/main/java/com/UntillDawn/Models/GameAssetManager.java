package com.UntillDawn.Models;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

public class GameAssetManager {
    public static Skin skin;

    public static void load() {
        skin = new Skin(Gdx.files.internal("skins/biological-attack/skin/biological-attack-ui.json"));
    }

    public static void dispose() {
        if (skin != null) skin.dispose();
    }
}

