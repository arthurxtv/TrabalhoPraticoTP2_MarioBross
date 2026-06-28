package com.Luiz.SuperMario;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;

public class TelaVitoria {
    private SpriteBatch batch;
    private BitmapFont font;
    private ObjetosDoJogo jogo;
    private boolean jogarNovamenteSelecionado = true;

    public TelaVitoria(ObjetosDoJogo jogo) {
        this.jogo = jogo;
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.setColor(Color.WHITE);
    }

    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        // Controles de seleção
        if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN) || Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)) {
            jogarNovamenteSelecionado = false;
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.UP) || Gdx.input.isKeyJustPressed(Input.Keys.LEFT)) {
            jogarNovamenteSelecionado = true;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            if (jogarNovamenteSelecionado) {
                jogo.reiniciarjogo();
            } else {
                Gdx.app.exit();
            }
        }

        // Desenha a tela
        batch.begin();
        
        font.getData().setScale(2.5f);
        font.setColor(Color.GREEN);
        font.draw(batch, "PARABÉNS! VOCÊ VENCEU!", Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f + 100, 0, Align.center, false);

        font.getData().setScale(1.5f);
        if (jogarNovamenteSelecionado) {
            font.setColor(Color.YELLOW);
            font.draw(batch, "> JOGAR NOVAMENTE <", Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f, 0, Align.center, false);
            font.setColor(Color.WHITE);
            font.draw(batch, "SAIR", Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f - 50, 0, Align.center, false);
        } else {
            font.setColor(Color.WHITE);
            font.draw(batch, "JOGAR NOVAMENTE", Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f, 0, Align.center, false);
            font.setColor(Color.YELLOW);
            font.draw(batch, "> SAIR <", Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f - 50, 0, Align.center, false);
        }

        batch.end();
    }

    public void dispose() {
        batch.dispose();
        font.dispose();
    }
}