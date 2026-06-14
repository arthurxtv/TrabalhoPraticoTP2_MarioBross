package com.Luiz.SuperMario;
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
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;

public class ObjetosDoJogo extends ApplicationAdapter {
    TiledMap map;
    OrthogonalTiledMapRenderer mapRenderer;
    private SpriteBatch batch;
    private Texture texturaGoomba;
    private Sprite[] goombas;
    private static final int GOOMBA_WIDTH  = 20;
    private static final int GOOMBA_HEIGHT = 20;
    private final float[] goombaX = { 300f, 500f, 350f };
    private final float[] goombaY = {   15f,   15f,   15f };
    private float posx;
    private float posy;
    private float velocidade;
    OrthographicCamera camera;
    float mapWidth;
    float halfW;
    float halfH;
    private Personagem personagem;
    private Texture texturaMario;

    private float velocidadeY = 0;
    private float gravidade  = -600f;
    private float pulo = 300f;
    private float chao = 15f; // mesma altura inicial do posy
    private boolean noChao = true;
    private boolean olhandoParaDireita = true;

    @Override
    public void create() {
        batch = new SpriteBatch();
        map = new TmxMapLoader().load("mapa1.tmx");
        mapRenderer = new OrthogonalTiledMapRenderer(map);
        texturaMario = new Texture("Mario85.png");
        personagem = new Personagem(new Sprite(texturaMario), (TiledMapTileLayer) map.getLayers().get(0));
        personagem.setPosition(posx, posy);
        personagem.setSize(42, 28);
        posx = 50;
        posy = 15;
        velocidade = 200;//aumentei a velocidade do movimento do Mario 
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        MapProperties props = map.getProperties();
        int tileWidth = props.get("tilewidth", Integer.class);
        int mapTilesX = props.get("width", Integer.class);
        mapWidth = tileWidth * mapTilesX;

        texturaGoomba = new Texture("Goomba.png");
        goombas = new Sprite[goombaX.length];
        for (int i = 0; i < goombas.length; i++) {
            goombas[i] = new Sprite(texturaGoomba);
            goombas[i].setPosition(goombaX[i], goombaY[i]);
            goombas[i].setSize(GOOMBA_WIDTH, GOOMBA_HEIGHT);
        }
    }

    @Override
    public void render() {
        this.moverMario();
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

        
        for (Sprite g : goombas) {
            g.draw(batch);
        }
        
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        texturaMario.dispose();
        texturaGoomba.dispose();
        map.dispose();
    }

    private void moverMario() {
        float delta = Gdx.graphics.getDeltaTime(); //essa função serve somente para deixar o movimento do Mario mais fluido resumindo, pesquisei na biblioteca do lib, confiram dps
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            if (personagem.getX() < mapWidth - 42) { //mudei para 42 pois foi o valor definidor para a textura do mario quando foi desenhado
                personagem.setX(personagem.getX() + velocidade * delta);
            }
            
            if (!olhandoParaDireita) {
                personagem.flip(true, false);//função flip serve simplesmente para inverter a textura, é da biblioteca do Lib
                olhandoParaDireita = true;
            }

        }
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            if (personagem.getX() > 0) {
                personagem.setX(personagem.getX() - velocidade * delta);
            }
            personagem.setX(Math.max(0, Math.min(personagem.getX(), mapWidth - 42)));
            
            if (olhandoParaDireita) {
                personagem.flip(true, false);
                olhandoParaDireita = false;
            }

        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.UP) && noChao) {
            velocidadeY = pulo;
            noChao = false;
        }

        //simula gravidade, aumenta a velocidade do pulo 
        velocidadeY += gravidade * delta;
        personagem.setY(personagem.getY() + velocidadeY * delta);


        if(personagem.getY() <= chao){ // "<=" pois depende do frame que irá pousar do mapa, ent qualquer valor que passar no chão será corrigido dnv :)
            velocidadeY = 0;
            personagem.setY(chao);
            noChao = true; //isso permite pular dnv
        }
    }
}