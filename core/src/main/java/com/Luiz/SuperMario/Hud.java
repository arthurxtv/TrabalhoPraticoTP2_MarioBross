package com.Luiz.SuperMario;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Hud {
    // placar de pontos
    private BitmapFont fonte;
    private int pontos = 0;
    private OrthographicCamera cameraFixa; // camera fixada, usada para placar
    public String mensagemBonus = "";
    

    // contagem de tempo
    private BitmapFont timer;
    private float tempo = 0f;

    // texto do mundo atual
    private BitmapFont mundo;
    private String numeroDoMundo = "1 - 1";

    Personagem personagem;

    public Hud() {
        fonte = new BitmapFont();
        fonte.setColor(Color.WHITE);
        fonte.getData().setScale(1.5f);

        cameraFixa = new OrthographicCamera();
        cameraFixa.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        timer = new BitmapFont();
        timer.setColor(Color.WHITE);
        timer.getData().setScale(1.5f);

        // desenhar o texto
        mundo = new BitmapFont();
        mundo.setColor(Color.WHITE);
        mundo.getData().setScale(1.5f);
    }

    public void update(float deltaTime) {
        this.tempo += deltaTime;
    }

    public void mostrarBonus(String texto){
       this.mensagemBonus = texto; 
    }

    public void dispose(){
        fonte.dispose();
        timer.dispose();
        mundo.dispose();
    }

    public void draw(SpriteBatch batch, int vidas){
        //deixei só a camera fixa pois as 3 cameras estavam fazendo a mesma coisa
        cameraFixa.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        batch.setProjectionMatrix(cameraFixa.combined);
        batch.begin();

        //para os pontos
        fonte.draw(batch, "PONTOS\n" + pontos, 20, Gdx.graphics.getHeight() - 20);

        //para o tempo
        timer.draw(batch, "TEMPO\n" + (int)tempo, Gdx.graphics.getWidth() / 2f - 50, Gdx.graphics.getHeight() - 20);

        //para o mundo
        mundo.draw(batch, "MUNDO\n" + numeroDoMundo, Gdx.graphics.getWidth() - 100, Gdx.graphics.getHeight() - 20); 

        //para as vidas
        fonte.draw(batch, "VIDAS\n" + vidas, Gdx.graphics.getWidth() /3f - 60 ,Gdx.graphics.getHeight() - 20);

        if(!mensagemBonus.isEmpty()){
            fonte.draw(batch, "BÔNUS\n" + mensagemBonus, Gdx.graphics.getWidth() - 350, Gdx.graphics.getHeight()-   20);
        }
        batch.end();
    }

    public int getPontos() {
        return pontos;
    }

    public void setPontos(int pontos) {
        this.pontos = pontos;
    }

    public float getTempo() {
        return tempo;
    }

    public void setTempo(float tempo) {
        this.tempo = tempo;
    }

    public String getNumeroDoMundo() {
        return numeroDoMundo;
    }

    public void setNumeroDoMundo(String numeroDoMundo) {
        this.numeroDoMundo = numeroDoMundo;
    }

    public void adicionarPontos(int quantidade) {
        this.pontos += quantidade;
    }

    public String getMensagemBonus() {
        return mensagemBonus;
    }

    public void setMensagemBonus(String mensagemBonus) {
        this.mensagemBonus = mensagemBonus;
    }
}
