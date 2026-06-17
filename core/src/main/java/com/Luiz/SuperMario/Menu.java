package com.Luiz.SuperMario;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Align;

public class Menu extends ApplicationAdapter {

    private SpriteBatch batch;

    private Texture backgroundTexture;
    private Sprite background;

    private BitmapFont font;

    private final String titulo = "SUPER MARIO BROSS";
    private final String iniciar = "> INICIAR";
    private final String sair = "SAIR";

    private boolean iniciarSelecionado = true;

    @Override
    public void create() {
        batch = new SpriteBatch();

        // define o background com uma imagem do Mário.
        backgroundTexture = new Texture("imagem_mario.png");
        background = new Sprite(backgroundTexture);
        background.setColor(1f, 1f, 1f, 0.35f);

        font = new BitmapFont();
        font.getData().setScale(1.2f);
        font.setColor(Color.WHITE);

        // Centraliza o background
        float screenW = Gdx.graphics.getWidth();
        float screenH = Gdx.graphics.getHeight();
        background.setSize(screenW, screenH);
        background.setPosition(0, 0);
    }

    @Override
    public void render() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN) || Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)) {
            iniciarSelecionado = false;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.UP) || Gdx.input.isKeyJustPressed(Input.Keys.LEFT)) {
            iniciarSelecionado = true;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            if (iniciarSelecionado) {
                // inicializa o jogo em si.
                System.setProperty("SUPER_MARIO_START_GAME", "true");

            } else {
                Gdx.app.exit();
            }
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            Gdx.app.exit();
        }

        // Desenho e fundo
        batch.begin();
        batch.setColor(1f, 1f, 1f, 1f);
        batch.setColor(1f, 1f, 1f, 1f);
        background.draw(batch);

        // titulo
        font.getData().setScale(1.5f);
        font.setColor(Color.WHITE);
        font.draw(batch, titulo, Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() - 60, 0, Align.center, false);

        // botoes
        font.getData().setScale(1.2f);
        if (iniciarSelecionado) {
            font.setColor(Color.YELLOW);
            font.draw(batch, iniciar, Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f + 10, 0, Align.center, false);
            font.setColor(Color.WHITE);
            font.draw(batch, sair, Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f - 35, 0, Align.center, false);
        } else {
            font.setColor(Color.WHITE);
            font.draw(batch, iniciar, Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f + 10, 0, Align.center, false);
            font.setColor(Color.YELLOW);
            font.draw(batch, sair, Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f - 35, 0, Align.center, false);
        }

        font.setColor(Color.LIGHT_GRAY);
        font.getData().setScale(0.9f);
        font.draw(batch, "ENTER para confirmar", Gdx.graphics.getWidth() / 2f, 30, 0, Align.center, false);

        batch.end();
    }

    @Override
    public void dispose() {
        if (batch != null) batch.dispose();
        if (backgroundTexture != null) backgroundTexture.dispose();
        if (font != null) font.dispose();
    }
}

