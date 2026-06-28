package com.Luiz.SuperMario;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

public class Personagem extends Sprite {
    private float mapWidth;
    private float gravidade  = -1100f;
    private float pulo = 450;
    private float puloMaximo = 550;
    private float chao = 31f;
    private boolean noChao = true;
    private boolean olhandoParaDireita = true;
    private Vector2 velocidade = new Vector2();
    private float velocidadeMov = 60 * 2;
    private float velocidadeMovMaximo = 230;
    private TiledMapTileLayer coLayer;
    private int vidasMario = 3;
    Personagem personagem;
    ObjetosDoJogo objetosDoJogo;
    private Hud hud;

    public Personagem(Sprite sprite, TiledMapTileLayer coLayer, float mapWidth, ObjetosDoJogo objetosDoJogo, Hud hud){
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

    // coloquei um novo parâmetro referente a classe nova "TransiçãoCano"  e trava no início do método
    public void update(float delta, GerenciadorColisao gerenciador, boolean emTransicaoCano){
        if (emTransicaoCano) { //congela Mario (gravidade) durante a transição
            return;            
        }                    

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

        if(getY() <= chao){
            velocidade.y = 0;
            setY(chao);
            noChao = true;
            }

        boolean conlisaoY = false;

        //subida
        if(velocidade.y > 0){
            conlisaoY = gerenciador.isCellBlocked(getX(),(getY() + getHeight())) || gerenciador.isBonus(getX(),(getY() + getHeight()));
            if(gerenciador.isBonus(getX(),getY() + getHeight()) == true){
                bonus();
            }

            if(!conlisaoY){
                conlisaoY = gerenciador.isCellBlocked((getX() + getWidth() / 2),getY() + getHeight()) || gerenciador.isBonus(getX() + getWidth()/2, getY()+getHeight());
                if(gerenciador.isBonus(getX() + getWidth()/2, getY()+getHeight()) == true){
                    bonus();
                }
            }
            if(!conlisaoY){
                conlisaoY = gerenciador.isCellBlocked(getX() + getWidth(), getY() + getHeight()) || gerenciador.isBonus(getX() + getWidth(), getY() + getHeight());
                if(gerenciador.isBonus(getX() + getWidth(), getY() + getHeight()) == true){
                    bonus();
                }
            }
            if (conlisaoY) {
                velocidade.y = -50f; 
                
                int tileY = (int) ((getY() + getHeight()) / coLayer.getTileHeight());
                setY(tileY * coLayer.getTileHeight() - getHeight() - 1);
            }

            //descida
        }else if(velocidade.y < 0){
            conlisaoY = gerenciador.isCellBlocked(getX(), getY()) || gerenciador.isBonus(getX(), getY());

            if(!conlisaoY){
                conlisaoY = gerenciador.isCellBlocked (getX() + getWidth() / 2, getY()) || gerenciador.isBonus(getX() + getWidth()/2, getY());
            }
            if(!conlisaoY){
                conlisaoY = gerenciador.isCellBlocked(getX() + getWidth(), getY()) || gerenciador.isBonus(getX() + getWidth(), getY());
            }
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
        colisaoX = gerenciador.isCellBlocked(getX(), getY() + getHeight()) || gerenciador.isBonus(getX(), getY() + getHeight());

        if(!colisaoX){
            colisaoX = gerenciador.isCellBlocked(getX(), (getY() + getHeight() / 2)) || gerenciador.isBonus(getX(), (getY() + getHeight() / 2));
        }
        if(!colisaoX){
            colisaoX = gerenciador.isCellBlocked((getX()), (getY())) || gerenciador.isBonus((getX()), (getY()));
        }
        if(colisaoX){
            setX(oldX);
            velocidade.x = 0;
        }
        //direita
        }else if(velocidade.x > 0){
        colisaoX = gerenciador.isCellBlocked(getX() + getWidth(), getY() + getHeight()) || gerenciador.isBonus(getX() + getWidth(), getY() + getHeight());
        if(!colisaoX){
            colisaoX = gerenciador.isCellBlocked((getX() + getWidth()), (getY() + getHeight() /2)) ||  gerenciador.isBonus((getX() + getWidth()), (getY() + getHeight() /2));
        }
        if(!colisaoX){
            colisaoX = gerenciador.isCellBlocked((getX() + getWidth()), (getY())) || gerenciador.isBonus((getX() + getWidth()), (getY()));
        }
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
                    flip(true, false);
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
    
    public Vector2 getVelocidade() {
        return this.velocidade;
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

    public void bonus(){
        int numeroAleatorio = MathUtils.random(1,3);
        if(numeroAleatorio == 1){
            this.velocidadeMov+=50;
            hud.mostrarBonus("+50 VELOCIDADE");
            if(this.velocidadeMov > velocidadeMovMaximo){
                this.velocidadeMov = velocidadeMovMaximo;
                hud.mostrarBonus("VELOCIDADE MÁXIMA ANTIGIDA");
            }
        }
        else if(numeroAleatorio == 2){
            this.pulo+=50;
            hud.mostrarBonus("+50 PULO");
            if(this.pulo > puloMaximo){
                this.pulo = puloMaximo;
                hud.mostrarBonus("LIMITE DE PULO ANTIGO");
            }
        }
        else if(numeroAleatorio == 3){
            hud.mostrarBonus("+ TAMANHO");
            this.setSize(30, 40f);
            hud.mostrarBonus(" + TAMANHO MÁXIMO");
        }
    }

    public float getPulo() {
        return pulo;
    }

    public void setPulo(float pulo) {
        this.pulo = pulo;
    }

    public float getVelocidadeMov() {
        return velocidadeMov;
    }

    public void setVelocidadeMov(float velocidadeMov) {
        this.velocidadeMov = velocidadeMov;
    }
    
}