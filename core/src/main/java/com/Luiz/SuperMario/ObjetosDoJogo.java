package com.Luiz.SuperMario;

import java.util.ArrayList;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.utils.ScreenUtils;

public class ObjetosDoJogo extends ApplicationAdapter {
    TiledMap map;
    OrthogonalTiledMapRenderer mapRenderer;
    private SpriteBatch batch;

    private Texture TexturaMario;
    Personagem personagem;

    private Texture texturaGoomba;
    private ArrayList<Goomba> goombas;

    private Hud hud;

    private GerenciadorMusica musica;
    private GerenciadorMusica somMorteMario;
    
    OrthographicCamera camera;
    float mapWidth;
    float halfW;
    float halfH;

    GameOver telaGameOver;
    TelaVitoria telaVitoria;
    
    private static final int jogando = 0;
    private static final int gameover = 1;
    private static final int venceu = 2;
    private int estadoAtual = jogando;

    private GerenciadorColisao gerenciadorColisao;
    private GerenciadorMapas gerenciadorMapas;
    private TransicaoCano transicaoCano; //novo campo

    @Override
    public void create() {
        batch = new SpriteBatch(); 

        map = new TmxMapLoader().load("mapa1.1.tmx");
        mapRenderer = new OrthogonalTiledMapRenderer(map);

        MapProperties props = map.getProperties();
        int tileWidth = props.get("tilewidth", Integer.class);
        int mapTilesX = props.get("width", Integer.class);
        mapWidth = tileWidth * mapTilesX;

        hud = new Hud();

        TexturaMario = new Texture("Mario85.png");
        personagem = new Personagem(new Sprite(TexturaMario), (TiledMapTileLayer) map.getLayers().get(0), mapWidth, this, hud);

        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        texturaGoomba = new Texture("Goomba.png");
        goombas = new ArrayList<>();
            
        inicializarGoombas(); //inicializa os goombas

        musica = new GerenciadorMusica("MusicaFundo.mp3");
        musica.tocar();

        somMorteMario = new GerenciadorMusica("espera-eu-chegar.mp3");
        
        telaGameOver = new GameOver(null, this);
        telaVitoria = new TelaVitoria(this);

        gerenciadorMapas = new GerenciadorMapas(this);

        transicaoCano = new TransicaoCano(personagem, gerenciadorMapas, musica); //argumentos do TransicaoCano

        TiledMapTileLayer camadaColisao = (TiledMapTileLayer) map.getLayers().get(0);
        //transicaoCano como novo argumento de gerenciadorColisao
        gerenciadorColisao = new GerenciadorColisao(camadaColisao, musica, telaGameOver, this, hud,
                                                     gerenciadorMapas, transicaoCano); 
    }
    
    public GerenciadorColisao getGerenciadorColisao() {
        return gerenciadorColisao;
    }

    @Override
    public void render() {
        if(estadoAtual == jogando){
        float contar = Gdx.graphics.getDeltaTime();
        hud.update(contar);

        boolean travadoPorTransicao = transicaoCano.emTransicao(); //usado lá no personagem

        personagem.update(contar, gerenciadorColisao, travadoPorTransicao); //novo argumento

        transicaoCano.update(contar); //avança os estados, como vídeo/trocar mapa, pois ele está descendo o cano, deem uma olhada nisso dps

        if (!travadoPorTransicao) { //Os Goombas e a colisão vão pausar durante a transição
            for (Goomba g : goombas) {
                g.update(contar, gerenciadorColisao);
            }
            gerenciadorColisao.verificarColisaoInimigos(personagem, goombas, this);
        } 

        //verifica se o mário ganhou.
        if (gerenciadorMapas.getMapaAtual() == GerenciadorMapas.MAPA_PRINCIPAL && 
            personagem.getX() >= (mapWidth - 60f)) {
            musica.parar();
            setEstadoAtual(venceu);
        }

        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        halfW = camera.viewportWidth / 2;
        halfH = camera.viewportHeight / 2;

        camera.position.x = Math.max(halfW, Math.min(personagem.getX() + 16, mapWidth - halfW));
        camera.position.y = halfH;
        camera.update();

        mapRenderer.setView(camera);
        mapRenderer.render();

        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        personagem.draw(batch);

        for (Goomba g : goombas) {
            g.draw(batch);
        }
        
        batch.end();
        hud.draw(batch, personagem.getVidasMario());

        transicaoCano.render(batch); //desenha o vídeo
        }
        else if(estadoAtual == gameover){
            telaGameOver.render(Gdx.graphics.getDeltaTime());
        }else if (estadoAtual == venceu) {
            telaVitoria.render(Gdx.graphics.getDeltaTime());
        }
    }

    @Override
    public void dispose() {
        batch.dispose();
        TexturaMario.dispose();
        texturaGoomba.dispose();
        map.dispose();
        hud.dispose();
        musica.dispose();
        somMorteMario.dispose();
        if (telaVitoria != null) telaVitoria.dispose();
    }

    public void reiniciarjogo(){
        hud.setPontos(0);
        hud.setTempo(0f);
        gerenciadorMapas.resetarParaMapaPrincipal();
        personagem.setVidasMario(3);
        personagem.setBounds(0, 15, 22f, 29f);
        personagem.setVelocidadeMov(60*2);
        personagem.setPulo(450);
        

        inicializarGoombas();

        somMorteMario.parar();
        musica.tocar();
        hud.setMensagemBonus("");

        estadoAtual = jogando;
    }

    public int getEstadoAtual() {
        return estadoAtual;
    }

    void inicializarGoombas() {
        goombas.clear();
        for(int i = 0; i< 40; i++){
            float posx = 150 + (i*300);
            goombas.add(new Goomba(texturaGoomba, posx, 31f, 100));
        }
    }

    public void setEstadoAtual(int estadoAtual) {
        if (this.estadoAtual != gameover && estadoAtual == gameover) {
            somMorteMario.tocar();
        }
        this.estadoAtual = estadoAtual;
    }
}