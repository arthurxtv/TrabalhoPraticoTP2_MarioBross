package com.Luiz.SuperMario;
import java.util.ArrayList;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.utils.ScreenUtils;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont; //desenhar texto, pesquisar
import com.badlogic.gdx.graphics.Color; //novo import para definir cor do texto, pesquisar

public class ObjetosDoJogo extends ApplicationAdapter {
    TiledMap map;
    OrthogonalTiledMapRenderer mapRenderer;
    private SpriteBatch batch;

    private Texture TexturaMario;
    Personagem personagem;

    private Texture texturaGoomba;
    private ArrayList <Sprite> goombas; //mudei para arraylist para ter acesso a funções como por exemplo a de remover um elemento do array, coisa que o array normal não tem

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
    
    private static final int GOOMBA_WIDTH  = 20;
    private static final int GOOMBA_HEIGHT = 20;
    private final float[] goombaX = { 150f, 680f, 435f }; //final é que o valor não pode ser alterado quando inicializado o programa, isso evita bugs
    private final float[] goombaY = {   15f,   15f,   15f }; //final é que o valor não pode ser alterado quando inicializado o programa, isso evita bugs
    private float[] goombaVelo = {40f, 40f, 40f};
    private final float areaDosGoomba[] = {150f, 100f, 85f};
    private final float[] goombaXInicial = { 150f, 680f, 435f };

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


        texturaGoomba = new Texture("Goomba.png");
        goombas = new ArrayList <Sprite>();
        for (int i = 0; i < goombaX.length; i++) {
            Sprite g = new Sprite(texturaGoomba);
            g.setPosition(goombaX[i], goombaY[i]);
            g.setSize(GOOMBA_WIDTH, GOOMBA_HEIGHT);
            goombas.add(g);
        }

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

        
        for (Sprite g : goombas) {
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
             for (int i = 0; i < goombas.size(); i++){
                //tive que remover a varivale goombaVivo por conta da criação do arraylist
                Sprite g = goombas.get(i);
                float goombaX = g.getX() + goombaVelo[i] * delta;
                if(goombaX > goombaXInicial[i] + areaDosGoomba[i] || goombaX < goombaXInicial[i] - areaDosGoomba[i]){ //condição de inversão
                goombaVelo[i] = -goombaVelo[i]; //inverte a direção tropa
            }

            g.setPosition(goombaX, g.getY());
        }
        //o for foi feito de trás pra frente para ter uma remoção segura, como ele começa olhando pro vetor do inicio pro fim
        //pode acontecer de ser perdido a referencia do proximo elemento e dar erro, que foi o que aconteceu quando testei pela primeira vez
            for(int i = goombas.size()-1; i >= 0; i--){
                Sprite g = goombas.get(i);
                if(colisaMeg(personagem.getX(), personagem.getY(), personagem.getHeight(), personagem.getWidth(), g.getX(), g.getY(), g.getHeight(), g.getWidth())){
                    if(personagem.getY() > (g.getY() + g.getWidth())/2f){
                        goombas.remove(i);
                        //pontos para caso ocorra esta colisão
                        pontos += 100;
                    }
                    else{
                        personagem.tomarDano();
                    }
                }
            }
        }
    private boolean colisaMeg(float marioX, float marioY, float marioHeigth, float marioWidth, float inimigoX, float inimigoY, float inimigoHeigth, float inimigoWidth){
        if(marioX + marioWidth > inimigoX && marioX < inimigoX + inimigoWidth && marioY + marioWidth > inimigoY && marioY < inimigoY + inimigoHeigth){
            return true;
        }
        return false;
    }
}