package com.Luiz.SuperMario;

import com.badlogic.gdx.ApplicationAdapter;

public class MenuStarter extends ApplicationAdapter {

    private static final String START_GAME_PROP = "SUPER_MARIO_START_GAME";

    private ApplicationAdapter current;
    private boolean started;

    @Override
    public void create() {
        started = false;
        current = new Menu();
        current.create();
    }

    @Override
    public void render() {
        boolean shouldStart = !started
                && System.getProperty(START_GAME_PROP) != null
                && "true".equals(System.getProperty(START_GAME_PROP));

        if (!shouldStart) {
            current.render();
            return;
        }

        started = true;
        System.setProperty(START_GAME_PROP, "false");

        if (current != null) {
            current.dispose();
        }

        current = new ObjetosDoJogo();
        current.create();

        current.render();
    }

    @Override
    public void resize(int width, int height) {
        if (current != null) current.resize(width, height);
    }

    @Override
    public void pause() {
        if (current != null) current.pause();
    }

    @Override
    public void resume() {
        if (current != null) current.resume();
    }

    @Override
    public void dispose() {
        if (current != null) current.dispose();
    }
}


