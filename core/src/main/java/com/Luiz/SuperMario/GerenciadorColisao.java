package com.Luiz.SuperMario;

import java.util.ArrayList;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;

public class GerenciadorColisao {
    //para musica
    private GerenciadorMusica musica;

    //tela de gameover
    private GameOver gameOver;

    private ObjetosDoJogo objetosDoJogo;

    private GerenciadorMapas gerenciadorMapas;

    //tempo de controle. ele evita que aconteçam varias transições ao mesmo tempo
    private float tempoUltimaTransicao = 0f;

    private Hud hud;

    public GerenciadorColisao(TiledMapTileLayer coLayer, GerenciadorMusica musica, GameOver gameOver, ObjetosDoJogo objetosDoJogo, Hud hud, GerenciadorMapas gerenciadorMapas) {
        this.coLayer = coLayer;
        this.musica = musica;
        this.gameOver = gameOver;
        this.objetosDoJogo = objetosDoJogo;
        this.gerenciadorMapas = gerenciadorMapas;
        this.hud = hud;

        somMorteGoomba = Gdx.audio.newSound(Gdx.files.internal("michael.mp3"));
        somDano = Gdx.audio.newSound(Gdx.files.internal("hihi.mp3"));
    }

    private TiledMapTileLayer coLayer;
    private Sound somMorteGoomba;
    private Sound somDano;

    public void setCoLayer(TiledMapTileLayer novaCamada) {
        this.coLayer = novaCamada;
    }

    //Verifica se a tile é um cano (sistema de troca de mapa via cano)
    public boolean isCellCano(float x, float y) {
        if (coLayer == null) {
            return false;
        }

        Cell cell = coLayer.getCell((int) (x / coLayer.getTileWidth()), (int) (y / coLayer.getTileHeight()));
        return cell != null && cell.getTile() != null && cell.getTile().getProperties().containsKey("cano");
    }

    public void verificarEntradaCano(float x, float y, float width, float height) {
        tempoUltimaTransicao += Gdx.graphics.getDeltaTime();

        // Passa o centro do y do Mario para ver se teve a colisão com a boca do cano
        if (tempoUltimaTransicao > 1.2f && isCellCano(x + width / 2f, y)) {
            tempoUltimaTransicao = 0f; // Reseta o cronômetro
            gerenciadorMapas.alternarMapa();
        }
    }

    public boolean isCellBlocked(float x, float y) {
        if (coLayer == null) {
            return false;
        }

        Cell cell = coLayer.getCell((int) (x / coLayer.getTileWidth()), (int) (y / coLayer.getTileHeight()));
        return cell != null && cell.getTile() != null && cell.getTile().getProperties().containsKey("Blocked");
    }

    public void verificarColisaoInimigos(Personagem personagem, ArrayList<Goomba> goombas, ObjetosDoJogo jogo) {
        //o for foi feito de trás pra frente para ter uma remoção segura, como ele começa olhando pro vetor do inicio pro fim
        //pode acontecer de ser perdido a referencia do proximo elemento e dar erro, que foi o que aconteceu quando testei pela primeira vez
        for (int i = goombas.size() - 1; i >= 0; i--) {
            Goomba g = goombas.get(i);

            if (colisaMeg(personagem.getX(), personagem.getY(), personagem.getWidth(), personagem.getHeight(),
                g.getX(), g.getY(), g.getWidth(), g.getHeight())) {

                // Se o Mario estiver acima da metade do Goomba, mario pisa nele e ganha pts
                if (personagem.getY() > (g.getY() + g.getWidth()) / 1.5f) {
                    goombas.remove(i);
                    //grito do michael kkkk
                    somMorteGoomba.play(1f);

                    
                    hud.adicionarPontos(100);
                }
                else {
                    boolean tomouDano = personagem.tomarDano();
                    if(tomouDano){
                        somDano.play(1f);
                    }
                    if(personagem.Morreu()){
                        musica.parar();
                        objetosDoJogo.setEstadoAtual(1);
                        gameOver.show();
                    }
                }
            }
        }
    }

    private boolean colisaMeg(float marioX, float marioY, float marioWidth, float marioHeight, float inimigoX, float inimigoY, float inimigoWidth, float inimigoHeight) {
    return marioX + marioWidth > inimigoX && 
           marioX < inimigoX + inimigoWidth && 
           marioY + marioHeight > inimigoY && 
           marioY < inimigoY + inimigoHeight;
}
}
