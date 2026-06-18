package com.Luiz.SuperMario;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Goomba extends Inimigo{

    public Goomba(Texture textura, float xInicial, float yInicial, float areaMovimento) {
        super(new TextureRegion(textura), xInicial, yInicial, 20, 20, 40f, areaMovimento);
    }

    @Override
    public void update(float delta) {
        // Move o Goomba de acordo com aa velocidade e no tempo decorrido
        float novoX = getX() + velocidadeX * delta;

        //Inverter a direção do goomba
        if (novoX > xInicial + areaMovimento || novoX < xInicial - areaMovimento) {
            inverterDirecao();
        }

        setPosition(novoX, getY());
    }
}
