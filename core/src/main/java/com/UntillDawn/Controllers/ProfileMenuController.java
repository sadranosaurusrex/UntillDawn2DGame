package com.UntillDawn.Controllers;

import com.UntillDawn.Main;
import com.UntillDawn.View.MainMenu;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

public class ProfileMenuController extends Controller {

    public void registerBackButton(TextButton backButton, Main game) {
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new MainMenu(game));
            }
        });
    }
}
