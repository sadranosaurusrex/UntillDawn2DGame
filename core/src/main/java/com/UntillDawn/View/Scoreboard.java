package com.UntillDawn.View;

import com.UntillDawn.Controllers.ScoreboardController;
import com.UntillDawn.Main;
import com.UntillDawn.Models.Profile;
import com.UntillDawn.Models.GameAssetManager;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.google.gson.Gson;

import java.util.*;
import java.util.List;

public class Scoreboard implements Screen {
    private final Stage stage;
    private final Skin skin;
    private final Main game;
    private final ScoreboardController controller = new ScoreboardController();
    private TextButton backButton;
    private Table listTable;
    private List<Profile> profiles;
    private SortOption currentSort = SortOption.SCORE;

    private enum SortOption {
        SCORE, USERNAME, KILLS, SURVIVAL
    }

    public Scoreboard(Main game) {
        this.game = game;
        this.stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
        this.skin = GameAssetManager.skin;

        Table rootTable = new Table();
        rootTable.setFillParent(true);
        stage.addActor(rootTable);

        Label title = new Label("Scoreboard", skin, "title");

        listTable = new Table(skin);
        ScrollPane scrollPane = new ScrollPane(listTable, skin);
        scrollPane.setFadeScrollBars(false);
        scrollPane.setScrollingDisabled(true, false);

        // Sorting Buttons
        Table sortButtons = new Table();
        sortButtons.add(new Label("Sort by: ", skin));
        sortButtons.add(createSortButton("Score", SortOption.SCORE));
        sortButtons.add(createSortButton("Username", SortOption.USERNAME));
        sortButtons.add(createSortButton("Kills", SortOption.KILLS));
        sortButtons.add(createSortButton("Survival Time", SortOption.SURVIVAL));

        // Back Button
        backButton = new TextButton("Back", skin);
        backButton.addListener(event -> {
            if (event.toString().equals("touchUp")) {
                // Replace this line with screen switching logic if needed
                Gdx.app.exit();
            }
            return true;
        });

        // Layout
        rootTable.top().pad(20);
        rootTable.add(title).colspan(2).padBottom(10).row();
        rootTable.add(sortButtons).padBottom(10).row();
        rootTable.add(scrollPane).width(500).height(350).padBottom(10).row();
        rootTable.add(backButton).padTop(10);

        loadProfiles();
        updateList(currentSort);
    }

    private TextButton createSortButton(String label, final SortOption option) {
        TextButton button = new TextButton(label, skin);
        button.addListener(event -> {
            if (event.toString().equals("touchUp")) {
                updateList(option);
            }
            return true;
        });
        return button;
    }

    private void loadProfiles() {
        profiles = new ArrayList<>();
        Gson gson = new Gson();
        FileHandle profileDir = Gdx.files.local("profiles/");

        if (!profileDir.exists() || !profileDir.isDirectory()) return;

        FileHandle[] files = profileDir.list(".json");
        for (FileHandle file : files) {
            try {
                Profile profile = gson.fromJson(file.readString(), Profile.class);
                profiles.add(profile);
            } catch (Exception ignored) {
                // Skip corrupt or unreadable profile
            }
        }
    }

    private void updateList(SortOption option) {
        currentSort = option;

        Comparator<Profile> comparator;
        switch (option) {
            case USERNAME:
                comparator = Comparator.comparing(p -> p.username.toLowerCase());
                break;
            case KILLS:
                comparator = (p1, p2) -> Integer.compare((int)p2.kills, (int)p1.kills);
                break;
            case SURVIVAL:
                comparator = (p1, p2) -> Integer.compare((int)p2.survivalTime, (int)p1.survivalTime);
                break;
            case SCORE:
            default:
                comparator = (p1, p2) -> Integer.compare((int)p2.score, (int)p1.score);
                break;
        }

        profiles.sort(comparator);
        listTable.clear();

        int count = Math.min(10, profiles.size());
        Profile currentUser = game.getProfile();

        for (int i = 0; i < count; i++) {
            Profile p = profiles.get(i);
            String line = String.format("%d. %s | Score: %d | Kills: %d | Survival: %ds",
                i + 1, p.username, (int)p.score, (int)p.kills, (int)p.survivalTime);

            Label label = new Label(line, skin);
            label.setAlignment(Align.left);

            // Visual highlight for top 3
            if (i == 0) label.setColor(Color.GOLD);
            else if (i == 1) label.setColor(Color.LIGHT_GRAY);
            else if (i == 2) label.setColor(Color.ORANGE);

            // Highlight for current user
            if (currentUser != null && currentUser.username.equals(p.username)) {
                //label.setStyle(new Label.LabelStyle(skin.getFont("default-font"), Color.GREEN));
            }

            listTable.add(label).left().pad(5).row();
        }

        if (count == 0) {
            listTable.add(new Label("No profiles found.", skin)).left().pad(5).row();
        }
    }

    @Override
    public void show() {
        controller.registerBackButton(backButton, game);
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

    @Override
    public void dispose() {
        stage.dispose();
    }
}
