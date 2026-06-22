package com.Luiz.SuperMario;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Vector2;

public class Personagem extends Sprite {
    private float mapWidth;
    private float gravidade  = -1100f;
    private float pulo = 430;
    private float chao = 31f;
    private boolean noChao = true;
    private boolean olhandoParaDireita = true;
    private Vector2 velocidade = new Vector2();
    private float velocidadeMov = 60 * 2;
    private TiledMapTileLayer coLayer;
    private int vidasMario = 3;
    Personagem personagem;
    ObjetosDoJogo objetosDoJogo;
    private Hud hud;

    public Personagem(Sprite sprite, TiledMapTileLayer coLayer, float mapWidth, ObjetosDoJogo objetosDoJogo, Hud hud){ // usado o TiledMapTileLayer para pode acessar a posição de cada tile
        super(sprite);
        this.coLayer = coLayer;
        this.mapWidth = mapWidth;
        this.objetosDoJogo = objetosDoJogo;
        this.hud = hud;
    }

    public void setCoLayer(TiledMapTileLayer coLayer) {
        this.coLayer = coLayer;
    }

    public void setMapWidth(float mapWidth) {
        this.mapWidth = mapWidth;
    }

    public void draw(SpriteBatch spriteBatch){
        super.draw(spriteBatch);
    } 

    public void update(float delta, GerenciadorColisao gerenciador){
        moverMario();
        float oldX = getX();

        //simula gravidade, aumenta a velocidade do pulo 
        velocidade.y += gravidade * delta;
        float maxVelocidadeQueda = 400f;
        if(velocidade.y > pulo){
            velocidade.y = pulo;
        }else if(velocidade.y < -maxVelocidadeQueda){
            velocidade.y = -maxVelocidadeQueda;
        }

        setY(getY() + velocidade.y * delta);

        if(getY() <= chao){ // "<=" pois depende do frame que irá pousar do mapa, ent qualquer valor que passar no chão será corrigido dnv :)
            velocidade.y = 0;
            setY(chao);
            noChao = true; //isso permite pular dnv
            }

        boolean conlisaoY = false;

        //subida
        if(velocidade.y > 0){
            //canto superior esquerdo do tile
            conlisaoY = gerenciador.isCellBlocked(getX(),(getY() + getHeight()));

            //centro esquerdo do tile
            if(!conlisaoY){
                conlisaoY = gerenciador.isCellBlocked((getX() + getWidth() / 2),getY() + getHeight());
            }
            //canto inferior esquerdo do tile
            if(!conlisaoY){
                conlisaoY = gerenciador.isCellBlocked(getX() + getWidth(), getY() + getHeight());
            }
            if (conlisaoY) {
                // Corrige o bug do mário n ter animação de descida ao bater em bloco especial.
                //Desce suavemente
                velocidade.y = -50f; 
                
                // Reposiciona o Mario exatamente 1px embaixo do bloco
                int tileY = (int) ((getY() + getHeight()) / coLayer.getTileHeight());
                setY(tileY * coLayer.getTileHeight() - getHeight() - 1);
            }

            //descida
        }else if(velocidade.y < 0){
            //canto superior esquerdo
            conlisaoY = gerenciador.isCellBlocked(getX(), getY());

            //tile do meio
            if(!conlisaoY){
                conlisaoY = gerenciador.isCellBlocked (getX() + getWidth() / 2, getY());
            }
            //canto inferior esquerdo
            if(!conlisaoY){
                conlisaoY = gerenciador.isCellBlocked(getX() + getWidth(), getY());
            }
            //se ocorreu colisão no eixo y
            if(conlisaoY){
                velocidade.y = 0;
                noChao = true;

                int tileY = (int) (getY() / coLayer.getTileHeight());
   
                setY((tileY + 1) * coLayer.getTileHeight());
        }
    }
    
    setX(getX() + velocidade.x * delta);
    boolean colisaoX = false;
    //esquerda
    if(velocidade.x < 0){
        //Aqui está sendo visto se a aconteceu uma colisão no eixo x com alguma tile do canto superior esquerdo que tem a chave que foi definida (blocked)
        colisaoX = gerenciador.isCellBlocked(getX(), getY() + getHeight());

        //Aqui está sendo visto se a aconteceu uma colisão no eixo x com algum tile do meio que tem a chave que foi definida (blocked)
        if(!colisaoX){
            colisaoX = gerenciador.isCellBlocked(getX(), (getY() + getHeight() / 2));
        }
        //Aqui está sendo visto se a aconteceu uma colisão no eixo x com alguma tile do canto inferior esquerdo que tem a chave que foi definida (blocked)
        if(!colisaoX){
            colisaoX = gerenciador.isCellBlocked((getX()), (getY()));
        }
        if(colisaoX){
            setX(oldX);
            velocidade.x = 0;
        }
        //direita
        }else if(velocidade.x > 0){
        //aqui vai ser basicamente a mesma coisa dos testes anteriores
        //a diferença é que lá era pra quando o mario se movesse para a esquerda, aqui no caso é para direita

        //canto superior direito
        colisaoX = gerenciador.isCellBlocked(getX() + getWidth(), getY() + getHeight());
        //tile do meio na direita
        if(!colisaoX){
            colisaoX = gerenciador.isCellBlocked((getX() + getWidth()), (getY() + getHeight() /2));
        }
        //canto inferior direito
        if(!colisaoX){
            colisaoX = gerenciador.isCellBlocked((getX() + getWidth()), (getY()));
        }
        //se ocorreu colisão no eixo x 
        if(colisaoX){
            setX(oldX);
            velocidade.x = 0;
        }
    }
    gerenciador.verificarEntradaCano(getX(), getY(), getWidth(), getHeight());
}

    private void moverMario() {
        velocidade.x = 0;
            if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
                velocidade.x = velocidadeMov;
                if (!olhandoParaDireita) {
                    flip(true, false);//função flip serve simplesmente para inverter a textura, é da biblioteca do Lib
                    olhandoParaDireita = true;

                }
            }
            if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
                velocidade.x = -velocidadeMov;
                setX(Math.max(0, Math.min(getX(), mapWidth - 42)));
            
            if (olhandoParaDireita) {
                flip(true, false);
                olhandoParaDireita = false;
            }

        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.UP) && noChao) {
            velocidade.y = pulo;
            noChao = false;
        }
    }

    public boolean tomarDano(){
        if(vidasMario > 0){
            vidasMario --;
            this.setPosition(50, 15);
            return true;
        }
        else{
            return false;
        }
    }

    public boolean Morreu(){
        if(vidasMario <= 0){
            hud.setPontos(0);
            hud.setTempo(0f);
            return true;
        }
        return false;
    }

    public int getVidasMario() {
        return vidasMario;
    }

    public void setVidasMario(int vidasMario) {
        this.vidasMario = vidasMario;
    }    
}