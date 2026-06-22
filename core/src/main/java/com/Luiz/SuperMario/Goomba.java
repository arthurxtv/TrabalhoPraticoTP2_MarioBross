package com.Luiz.SuperMario;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Goomba extends Inimigo{

    public Goomba(Texture textura, float xInicial, float yInicial, float areaMovimento) {
        super(new TextureRegion(textura), xInicial, yInicial, 20, 20, 40f, areaMovimento);
    }

    // Na classe Goomba
    @Override
    public void update(float delta, GerenciadorColisao gerenciador) {
        float antX = getX();
        float novoX = antX + velocidadeX * delta;
        
        
        // Se o gomba vai para a direita, verifica a borda direita. Se for para a esquerda, checa o novoX.
        float checarX = (velocidadeX > 0) ? (novoX + getWidth()) : novoX;
        
        // verifica a colisão na altura do Goomba para ver se ele bateu em alguma coisa
        boolean bateuNoBloco = gerenciador.isCellBlocked(checarX, getY() + (getHeight()));

        // se ele bater no bloco do cenário ou atingir o limite da área de movimento original, troca de direção
        if (bateuNoBloco || novoX > xInicial + areaMovimento || novoX < xInicial - areaMovimento) {
            inverterDirecao();
            novoX = antX; 
        }

        setPosition(novoX, getY());
    }
}
