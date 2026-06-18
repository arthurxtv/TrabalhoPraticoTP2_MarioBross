package com.Luiz.SuperMario;
import java.util.ArrayList;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer; //desenhar texto, pesquisar
import com.badlogic.gdx.utils.ScreenUtils; //novo import para definir cor do texto, pesquisar

public class ObjetosDoJogo extends ApplicationAdapter {
    TiledMap map;
    OrthogonalTiledMapRenderer mapRenderer;
    private SpriteBatch batch;

    private Texture TexturaMario;
    Personagem personagem;

    private Texture texturaGoomba;
    private ArrayList<Goomba> goombas; //mudei para arraylist para ter acesso a funções como por exemplo a de remover um elemento do array, coisa que o array normal não tem

    //placar de pontos
    private BitmapFont fonte; 
    private int pontos = 0;
    private OrthographicCamera cameraFixa; //camera fixada, usada para placar

    //contagem de tempo
    private BitmapFont timer;
    private float tempo = 0f; 
    private OrthographicCamera cameraTimer;

    //texto do mundo atual
    private BitmapFont mundo;
    private String numeroDoMundo = "1 - 1"; 
    private OrthographicCamera cameraDoMundo;

    //para musica
    private GerenciadorMusica musica;
    
    OrthographicCamera camera;
    float mapWidth;
    float halfW;
    float halfH;

    @Override
    public void create() {
        batch = new SpriteBatch(); 

        map = new TmxMapLoader().load("mapa1.tmx");
        mapRenderer = new OrthogonalTiledMapRenderer(map);

        MapProperties props = map.getProperties();
        int tileWidth = props.get("tilewidth", Integer.class);
        int mapTilesX = props.get("width", Integer.class);
        mapWidth = tileWidth * mapTilesX;
        
        TexturaMario = new Texture("Mario85.png");
        personagem = new Personagem(new Sprite(TexturaMario), (TiledMapTileLayer) map.getLayers().get(0), mapWidth);

        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());


        // vai inicializar a lista dos Goombas usando a nova classe agora
        texturaGoomba = new Texture("Goomba.png");
        goombas = new ArrayList<>();
        
        // Adiciona os Goomba com suas configurações originais (X, Y, Raio de movimento)
        goombas.add(new Goomba(texturaGoomba, 150f, 31f, 150f));
        goombas.add(new Goomba(texturaGoomba, 680f, 31f, 100f));
        goombas.add(new Goomba(texturaGoomba, 435f, 31f, 85f));

        fonte = new BitmapFont();
        fonte.setColor(Color.WHITE);
        fonte.getData().setScale(1.5f);

        cameraFixa = new OrthographicCamera();
        cameraFixa.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        
        timer = new BitmapFont();
        timer.setColor(Color.WHITE);
        timer.getData().setScale(1.5f);
        
        cameraTimer = new OrthographicCamera();
        cameraTimer.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        //nova camera para o mundo atual 
        cameraDoMundo = new OrthographicCamera();
        cameraDoMundo.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        //desenhar o texto 
        mundo = new BitmapFont();
        mundo.setColor(Color.WHITE);
        mundo.getData().setScale(1.5f);

        //colocar a musica do fundo
        musica = new GerenciadorMusica("MusicaFundo.mp3");
        musica.tocar();
       
    }

    @Override
    public void render() {
        float contar = Gdx.graphics.getDeltaTime(); //pegar o tempo decorrido
        tempo += contar; //ir contando

        personagem.update(Gdx.graphics.getDeltaTime());
        this.moverGoomba();
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        halfW = camera.viewportWidth / 2;
        halfH = camera.viewportHeight / 2;

        camera.position.x = Math.max(halfW, Math.min(personagem.getX() + 16, mapWidth - halfW));
        camera.position.y = halfH;
        camera.update();

        //resolve o problema de maximizar a tela, tava dando pau
        cameraFixa.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        cameraTimer.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        cameraDoMundo.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight()); //mesmo esquema

        mapRenderer.setView(camera);
        mapRenderer.render();

        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        personagem.draw(batch);

        
        for (Goomba g : goombas) {
            g.draw(batch);
        }
        
        batch.end();

        //para os pontos
        batch.setProjectionMatrix(cameraFixa.combined);
        batch.begin();
        fonte.draw(batch, "PONTOS\n" + pontos, 20, Gdx.graphics.getHeight() - 20);
        batch.end();

        //para o tempo
        batch.setProjectionMatrix(cameraTimer.combined);
        batch.begin();
        timer.draw(batch, "TEMPO\n" + (int)tempo, Gdx.graphics.getWidth() / 2f - 50, Gdx.graphics.getHeight() - 20);
        batch.end();

        //para o mundo
        batch.setProjectionMatrix(cameraDoMundo.combined);
        batch.begin();
        mundo.draw(batch, "MUNDO\n" + numeroDoMundo, Gdx.graphics.getWidth() - 100, Gdx.graphics.getHeight() - 20); 
        batch.end();

        //para as vidas
        batch.setProjectionMatrix(cameraFixa.combined);
        batch.begin();
        fonte.draw(batch, "VIDAS\n" + personagem.getVidasMario(), Gdx.graphics.getWidth() /2f - 50 ,Gdx.graphics.getHeight() - 80);
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        TexturaMario.dispose();
        texturaGoomba.dispose();
        map.dispose();
        
        fonte.dispose(); 
        timer.dispose();
        mundo.dispose();

        musica.dispose();
    }

     private void moverGoomba() {
        float delta = Gdx.graphics.getDeltaTime(); 
        
        // Atualiza as posições dos goombas
        for (Goomba g : goombas) {
            g.update(delta);
        }
        //o for foi feito de trás pra frente para ter uma remoção segura, como ele começa olhando pro vetor do inicio pro fim
        //pode acontecer de ser perdido a referencia do proximo elemento e dar erro, que foi o que aconteceu quando testei pela primeira vez
        for (int i = goombas.size() - 1; i >= 0; i--) {
            Goomba g = goombas.get(i);
            
            if (colisaMeg(personagem.getX(), personagem.getY(), personagem.getHeight(), personagem.getWidth(), 
                         g.getX(), g.getY(), g.getHeight(), g.getWidth())) {
                
                // Se o Mario estiver acima da metade do Goomba, mario pisa nele e ganha pts
                if (personagem.getY() > (g.getY() + g.getWidth()) / 2f) {
                    goombas.remove(i);
                    pontos += 100; // + pontos
                } else {
                    personagem.tomarDano(); // Mario toma dano
                }
            }
        }
    }
    private boolean colisaMeg(float marioX, float marioY, float marioHeigth, float marioWidth, float inimigoX, float inimigoY, float inimigoHeigth, float inimigoWidth){
        return marioX + marioWidth > inimigoX && marioX < inimigoX + inimigoWidth && marioY + marioWidth > inimigoY && marioY < inimigoY + inimigoHeigth;
    }
}