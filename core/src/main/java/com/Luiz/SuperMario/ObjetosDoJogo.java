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
    private Texture texturaGoomba;
    private Sprite[] goombas;
    private static final int GOOMBA_WIDTH  = 20;
    private static final int GOOMBA_HEIGHT = 20;
    private final float[] goombaX = { 150f, 680f, 435f }; //final é que o valor não pode ser alterado quando inicializado o programa, isso evita bugs
    private final float[] goombaY = {   15f,   15f,   15f }; //final é que o valor não pode ser alterado quando inicializado o programa, isso evita bugs
    private Sprite mario;
    private float posx;
    private float posy;
    private float velocidade;
    OrthographicCamera camera;
    float mapWidth;
    float halfW;
    float halfH;

    private float velocidadeY = 0;
    private float gravidade  = -600f;
    private float pulo = 300f;
    private float chao = 15f; 
    private boolean noChao = true;
    private boolean olhandoParaDireita = true;

    private boolean[] goombaVivo = {true, true, true };
    private float[] goombaVelo = {40f, 40f, 40f};
    private final float areaDosGoomba[] = {150f, 100f, 85f};
    private final float[] goombaXInicial = { 150f, 680f, 435f };

    @Override
    public void create() {
        batch = new SpriteBatch();
        TexturaMario = new Texture("Mario85.png"); 
        map = new TmxMapLoader().load("mapa1.tmx");
        mapRenderer = new OrthogonalTiledMapRenderer(map);
        mario = new Sprite(TexturaMario);
        posx = 50;
        posy = 15;
        velocidade = 80; 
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
        this.moverGoomba();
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
        batch.draw(mario, posx, posy, 42, 28);

        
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

    private void moverMario() {
        float delta = Gdx.graphics.getDeltaTime();
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            if (posx < mapWidth - mario.getWidth()) {
                posx += velocidade * delta;
            }
            
            if (!olhandoParaDireita) {
                mario.flip(true, false);
                olhandoParaDireita = true;
            }

        }
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            if (posx > 0) {
                posx -= velocidade * delta;
            }
            posx = Math.max(0, Math.min(posx, mapWidth - mario.getWidth()));
            
            if (olhandoParaDireita) {
                mario.flip(true, false);
                olhandoParaDireita = false;
            }

        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.UP) && noChao) {
            velocidadeY = pulo;
            noChao = false;
        }

        velocidadeY += gravidade * delta;
        posy += velocidadeY * delta;

        if(posy <= chao){ 
            velocidadeY = 0;
            posy = chao;
            noChao = true; 
        }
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