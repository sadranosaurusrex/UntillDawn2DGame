package com.UntillDawn.Controllers;

import com.UntillDawn.Models.HintModel;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

import java.util.Map;

public class HintMenuController extends Controller {

    private final HintModel model;

    public HintMenuController() {
        this.model = new HintModel();
    }

    public void populateHints(Table table, Skin skin) {
        addSection(table, skin, "Hero Hints", model.getHeroHints());
        addSection(table, skin, "Control Keys", model.getControlKeys());
        addSection(table, skin, "Cheat Codes", model.getCheatCodes());
        addSection(table, skin, "Abilities", model.getAbilities());
    }

    private void addSection(Table table, Skin skin, String title, Map<String, String> data) {
        table.add(new Label(title, skin, "title")).pad(10).row();
        for (Map.Entry<String, String> entry : data.entrySet()) {
            table.add(new Label("• " + entry.getKey() + ": " + entry.getValue(), skin)).left().pad(5).row();
        }
    }
}
