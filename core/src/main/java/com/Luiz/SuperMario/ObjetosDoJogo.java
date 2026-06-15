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
import com.badlogic.gdx.graphics.OrthographicCamera;

public class ObjetosDoJogo extends ApplicationAdapter {
    TiledMap map;
    OrthogonalTiledMapRenderer mapRenderer;
    private SpriteBatch batch;

    private Texture TexturaMario;
    Personagem personagem;

    private Texture texturaGoomba;
    private Sprite[] goombas;
    
    private static final int GOOMBA_WIDTH  = 20;
    private static final int GOOMBA_HEIGHT = 20;
    private final float[] goombaX = { 150f, 680f, 435f }; //final é que o valor não pode ser alterado quando inicializado o programa, isso evita bugs
    private final float[] goombaY = {   15f,   15f,   15f }; //final é que o valor não pode ser alterado quando inicializado o programa, isso evita bugs
    private boolean[] goombaVivo = {true, true, true };
    private float[] goombaVelo = {40f, 40f, 40f};
    private final float areaDosGoomba[] = {150f, 100f, 85f};
    private final float[] goombaXInicial = { 150f, 680f, 435f };
    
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
        goombas = new Sprite[goombaX.length];
        for (int i = 0; i < goombas.length; i++) {
            goombas[i] = new Sprite(texturaGoomba);
            goombas[i].setPosition(goombaX[i], goombaY[i]);
            goombas[i].setSize(GOOMBA_WIDTH, GOOMBA_HEIGHT);
        }
    }

    @Override
    public void render() {
        personagem.update(Gdx.graphics.getDeltaTime());
        this.moverGoomba();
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
        TexturaMario.dispose();
        texturaGoomba.dispose();
        map.dispose();
    }

     private void moverGoomba() {
        float delta = Gdx.graphics.getDeltaTime(); 
             for (int i = 0; i < goombas.length; i++){

                if(!goombaVivo[i]){
                    continue;
                } 

            goombaX[i] += goombaVelo[i] * delta;

            if(goombaX[i] > goombaXInicial[i] + areaDosGoomba[i] || goombaX[i] < goombaXInicial[i] - areaDosGoomba[i]){ //condição de inversão
                goombaVelo[i] = -goombaVelo[i]; //inverte a direção tropa
            }
            goombas[i].setPosition(goombaX[i], goombaY[i]);
        }
    }
}