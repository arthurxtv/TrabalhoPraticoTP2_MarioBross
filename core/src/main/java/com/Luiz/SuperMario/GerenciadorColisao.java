package com.Luiz.SuperMario;

import java.util.ArrayList;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Sound;

public class GerenciadorColisao {
    private GerenciadorMusica musica;
    private GameOver gameOver;
    private ObjetosDoJogo objetosDoJogo;
    private GerenciadorMapas gerenciadorMapas;
    private float tempoUltimaTransicao = 0f;
    private Hud hud;
    private TransicaoCano transicaoCano; // >>> ALTERADO: novo campo

    // >>> ALTERADO: novo parâmetro "transicaoCano" no construtor
    public GerenciadorColisao(TiledMapTileLayer coLayer, GerenciadorMusica musica, GameOver gameOver,
                               ObjetosDoJogo objetosDoJogo, Hud hud, GerenciadorMapas gerenciadorMapas,
                               TransicaoCano transicaoCano) { // >>> ALTERADO
        this.coLayer = coLayer;
        this.musica = musica;
        this.gameOver = gameOver;
        this.objetosDoJogo = objetosDoJogo;
        this.gerenciadorMapas = gerenciadorMapas;
        this.hud = hud;
        this.transicaoCano = transicaoCano; // >>> ALTERADO

        somMorteGoomba = Gdx.audio.newSound(Gdx.files.internal("michael.mp3"));
        somDano = Gdx.audio.newSound(Gdx.files.internal("hihi.mp3"));
    }

    private TiledMapTileLayer coLayer;
    private Sound somMorteGoomba;
    private Sound somDano;

    public void setCoLayer(TiledMapTileLayer novaCamada) {
        this.coLayer = novaCamada;
    }

    public boolean isCellCano(float x, float y) {
        if (coLayer == null) {
            return false;
        }

        Cell cell = coLayer.getCell((int) (x / coLayer.getTileWidth()), (int) (y / coLayer.getTileHeight()));
        return cell != null && cell.getTile() != null && cell.getTile().getProperties().containsKey("cano");
    }

    public void verificarEntradaCano(float x, float y, float width, float height) {
        tempoUltimaTransicao += Gdx.graphics.getDeltaTime();

        if (transicaoCano.emTransicao()) return; // evita disparo duplicado durante a transição

        if (tempoUltimaTransicao > 1.2f
            && isCellCano(x + width / 2f, y)
            && Gdx.input.isKeyPressed(Input.Keys.DOWN)) {

            tempoUltimaTransicao = 0f;
            transicaoCano.iniciarTransicao("videoAnimacao.webm");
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
        for (int i = goombas.size() - 1; i >= 0; i--) {
            Goomba g = goombas.get(i);

            if (colisaMeg(personagem.getX(), personagem.getY(), personagem.getWidth(), personagem.getHeight(),
                g.getX(), g.getY(), g.getWidth(), g.getHeight())) {

                if (personagem.getY() > (g.getY() + g.getWidth()) / 1.5f) {
                    goombas.remove(i);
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

    public void verificarColisaoBonus(float x, float y, float width, float height) {
        float checkX = x + width / 2f;
        float checkY = y + height; // topo do Mario

        if (isBonus(checkX, checkY)) {
            int tileX = (int) (checkX / coLayer.getTileWidth());
            int tileY = (int) (checkY / coLayer.getTileHeight());

            Cell cell = coLayer.getCell(tileX, tileY);
        }
    }

    public boolean isBonus(float x, float y) {
        if (coLayer == null) {
            return false;
        }
        Cell cell = coLayer.getCell((int) (x / coLayer.getTileWidth()), (int) (y / coLayer.getTileHeight()));
        return cell != null && cell.getTile() != null && cell.getTile().getProperties().containsKey("Bonus");
    }

    private boolean colisaMeg(float marioX, float marioY, float marioWidth, float marioHeight, float inimigoX, float inimigoY, float inimigoWidth, float inimigoHeight) {
    return marioX + marioWidth > inimigoX && 
           marioX < inimigoX + inimigoWidth && 
           marioY + marioHeight > inimigoY && 
           marioY < inimigoY + inimigoHeight;
}
}