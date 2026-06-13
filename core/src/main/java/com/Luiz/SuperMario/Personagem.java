package com.Luiz.SuperMario;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public class Personagem extends Sprite {
    
    private Vector2 velocidade = new Vector2();

    private float velocidadeMov = 60 * 2, gravity = 60 * 1.8f;

    public Personagem(Sprite sprite){
        super(sprite);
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

        setX(getX() + velocidade.x * delta);
        setY(getY() + velocidade.y * delta);
    }
}
