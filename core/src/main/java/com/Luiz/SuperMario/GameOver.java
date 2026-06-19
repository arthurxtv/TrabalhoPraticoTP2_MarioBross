package com.Luiz.SuperMario;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

public class GameOver implements Screen {
    private Viewport viewport;
    private Stage stage;
    private Game game_;
    private SpriteBatch spriteBatch;
    private ObjetosDoJogo objetosDoJogo;

    public GameOver(Game game_, ObjetosDoJogo jogo) {
        this.game_ = game_;
        //o viewport vai definir a qualidade de pixels da tela e
        //a camera especifica da tela
        viewport = new FitViewport(Gdx.graphics.getWidth(),Gdx.graphics.getHeight(), new OrthographicCamera());
        spriteBatch = new SpriteBatch();
        stage = new Stage(viewport, spriteBatch);
        this.objetosDoJogo = jogo;

        //para a fonte
        Label.LabelStyle fonte = new Label.LabelStyle(new BitmapFont(), Color.WHITE);

        Table table = new Table();
        table.setFillParent(true);
        table.center();

        Label label_GO = new Label("GAME OVER", fonte);
        Label jogardenovo = new Label("CLIQUE PARA JOGAR NOVAMENTE", fonte);

        
        table.add(label_GO).expand();
        table.row();
        table.add(jogardenovo).expand().padTop(10f);


        stage.addActor(table);
    }

    @Override
    public void show() {
    }

    @Override
    public void render(float delta) {
        if(Gdx.input.justTouched()){
            objetosDoJogo.reiniciarjogo();
        }
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        stage.dispose();
        spriteBatch.dispose();
    }

}