package com.Luiz.SuperMario;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Vector2;

public class Personagem extends Sprite {
    
    private Vector2 velocidade = new Vector2();
    private float velocidadeMov = 60 * 2, gravity = 60 * 1.8f;
    private TiledMapTileLayer coLayer;

    public Personagem(Sprite sprite, TiledMapTileLayer coLayer){ // usado o TiledMapTileLayer para pode acessar a posição de cada tile
        super(sprite);
        this.coLayer = coLayer;
    }

    public void draw(SpriteBatch spriteBatch){
        super.draw(spriteBatch);
    } 

    public void update(float delta){
        velocidade.y -= gravity * delta;

        if(velocidade.y > velocidadeMov){
            velocidade.y = velocidadeMov;
        }else if(velocidade.y < velocidadeMov){
            velocidade.y = -velocidadeMov;
        }

        float oldY = getY();
        float oldX = getX();

        boolean colisaoX = false;
        boolean conlisaoY = false;

        setX(getX() + velocidade.x * delta);

        int tileHeight_ = coLayer.getTileHeight();
        int tileWidth_ = coLayer.getTileWidth();

        if(velocidade.x < 0){
            //Aqui está sendo visto se a aconteceu uma colisão no eixo x com alguma tile do canto superior esquerdo que tem a chave que foi definida (blocked)
            colisaoX = coLayer.getCell((int)(getX() / tileWidth_), (int) (( getY() / getHeight()) + tileHeight_)).getTile().getProperties().containsKey("Blocked");

            //Aqui está sendo visto se a aconteceu uma colisão no eixo x com algum tile do meio que tem a chave que foi definida (blocked)
            if(!colisaoX){
                colisaoX = coLayer.getCell((int)(getX() / tileWidth_), (int) (( getY() + getHeight() /2) / tileHeight_)).getTile().getProperties().containsKey("Blocked");
            }
            //Aqui está sendo visto se a aconteceu uma colisão no eixo x com alguma tile do canto inferior esquerdo que tem a chave que foi definida (blocked)
            if(!colisaoX){
                colisaoX = coLayer.getCell((int)(getX() / tileWidth_), (int) ( getY()/ tileHeight_)).getTile().getProperties().containsKey("Blocked");
            }
        }else if(velocidade.x > 0){
            //aqui vai ser basicamente a mesma coisa dos testes anteriores
            //a diferença é que lá era pra quando o mario se movesse para a esquerda, aqui no caso é para direita

            //canto superior direito
                colisaoX = coLayer.getCell((int)(getX() + getWidth() / tileWidth_), (int) (getY() + getHeight() / tileHeight_)).getTile().getProperties().containsKey("Blocked");
            //tile do meio na direita
            if(!colisaoX){
                colisaoX = coLayer.getCell((int)(getX() + getWidth() / tileWidth_), (int) (getY() / tileHeight_ /2)).getTile().getProperties().containsKey("Blocked");
            }
            //canto inferior direito
            if(!colisaoX){
                colisaoX = coLayer.getCell((int)(getX() + getWidth()/ tileWidth_), (int) (getY() / tileHeight_)).getTile().getProperties().containsKey("Blocked");
            }
            //se ocorreu colisão no eixo x 
            if(colisaoX){
                setX(oldX);
                velocidade.x = 0;
        }
        }
        setY(getY() + velocidade.y * delta);

        if(velocidade.y > 0){
            //canto superior esquerdo do tile
            conlisaoY = coLayer.getCell((int)(getX() / tileWidth_), (int) (getY() / tileHeight_)).getTile().getProperties().containsKey("Blocked");

            //centro esquerdo do tile
            if(!conlisaoY){
            conlisaoY = coLayer.getCell((int)(getX() + getWidth() / 2), (int) (getY() / tileHeight_)).getTile().getProperties().containsKey("Blocked");
            }
            //canto inferior esquerdo do tile
            if(!conlisaoY){
            conlisaoY = coLayer.getCell((int)(getX() + getWidth() / tileWidth_), (int) (getY() / tileHeight_)).getTile().getProperties().containsKey("Blocked");
            }
        }else if(velocidade.y < 0){
            //canto superior esquerdo
            conlisaoY = coLayer.getCell((int)(getX() / tileWidth_), (int) (getY() + getHeight() / tileHeight_)).getTile().getProperties().containsKey("Blocked");

            //tile do meio
            if(!conlisaoY){
                conlisaoY = coLayer.getCell((int)(getX() + getWidth() / tileWidth_), (int) (getY() + getWidth() / tileHeight_)).getTile().getProperties().containsKey("Blocked");

            }
            //canto inferior esquerdo
            if(!conlisaoY){
                conlisaoY = coLayer.getCell((int)(getX() + getWidth()), (int) (getY() + getHeight())).getTile().getProperties().containsKey("Blocked");
            }
            //se ocorreu colisão no eixo x
            if(conlisaoY){
                setY(oldY);
                velocidade.y = 0;
        }
        }

    }
}
