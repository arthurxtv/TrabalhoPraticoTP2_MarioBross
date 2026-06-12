package com.Luiz.SuperMario;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.tiled.TiledMap;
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
    private Texture TexturaMario;
    //novo-------------------------
    private Texture texturaGoomba;
    private Sprite[] goombas;
    private static final int GOOMBA_WIDTH  = 32;
    private static final int GOOMBA_HEIGHT = 32;
    // Posição X e Y de cada Goomba no mapa tropa 
    private final float[] goombaX = { 300f, 500f, 350f };
    private final float[] goombaY = {   0f,   0f,   0f };
    //-----------------------------
    private Sprite mario;
    private float posx;
    private float posy;
    private float velocidade;
    OrthographicCamera camera;
    float mapWidth;
    float halfW;
    float halfH;

    @Override
    public void create() {
        batch = new SpriteBatch();
        TexturaMario = new Texture("imagem_mario.png");
        map = new TmxMapLoader().load("mapa1.tmx");
        mapRenderer = new OrthogonalTiledMapRenderer(map);
        mario = new Sprite(TexturaMario);
        posx = 50;
        posy = 0;
        velocidade = 50;
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        MapProperties props = map.getProperties();
        int tileWidth = props.get("tilewidth", Integer.class);
        int mapTilesX = props.get("width", Integer.class);
        mapWidth = tileWidth * mapTilesX;

        //novo--------------------------------------------------
        texturaGoomba = new Texture("Goomba.png");
        goombas = new Sprite[goombaX.length];
        for (int i = 0; i < goombas.length; i++) {
            goombas[i] = new Sprite(texturaGoomba);
            goombas[i].setPosition(goombaX[i], goombaY[i]);
            goombas[i].setSize(GOOMBA_WIDTH, GOOMBA_HEIGHT);
        }
        //---------------------------------------------------------
    }

    @Override
    public void render() {
        this.moverMario();
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        halfW = camera.viewportWidth / 2;
        halfH = camera.viewportHeight / 2;

        camera.position.x = Math.max(halfW, Math.min(posx + 16, mapWidth - halfW));
        camera.position.y = halfH;
        camera.update();

        mapRenderer.setView(camera);
        mapRenderer.render();

        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        batch.draw(mario, posx, posy, 32, 48);

        //novo--------------------
        for (Sprite g : goombas) {
            g.draw(batch);
        }
        //------------------------
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        TexturaMario.dispose();
        /*novo*/texturaGoomba.dispose();
        map.dispose();
    }

    private void moverMario() {
        if (Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)) {
            if (posx < mapWidth - mario.getWidth()) {
                posx += velocidade;
            }
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.LEFT)) {
            if (posx > 0) {
                posx -= velocidade;
            }
        }
    }
}