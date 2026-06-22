package com.Luiz.SuperMario;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public abstract class Inimigo extends Sprite{
    protected float velocidadeX;
    protected float xInicial;
    protected float areaMovimento;

    public Inimigo(TextureRegion textura, float xInicial, float yInicial, float largura, float altura, float velocidade, float areaMovimento) {
        super(textura);
        this.xInicial = xInicial;
        this.areaMovimento = areaMovimento;
        this.velocidadeX = velocidade;
        
        // seta a posição e tamanho iniciais
        setPosition(xInicial, yInicial);
        setSize(largura, altura);
    }

    
    public abstract void update(float delta, GerenciadorColisao gerenciador);

    public void inverterDirecao() {
        velocidadeX = -velocidadeX;
    }
}
