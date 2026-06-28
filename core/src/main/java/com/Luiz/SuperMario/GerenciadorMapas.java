package com.Luiz.SuperMario;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;

public class GerenciadorMapas {
    private final ObjetosDoJogo jogo;
    
    // Constantes para identificar o estado do mapa atual
    public static final int MAPA_PRINCIPAL = 0;
    public static final int MAPA_SUBTERRANEO = 1;
    private int mapaAtual = MAPA_PRINCIPAL;

    public GerenciadorMapas(ObjetosDoJogo jogo) {
        this.jogo = jogo;
    }

    public void alternarMapa() {
        String proximoArquivoMapa;
        float novaPosicaoX;
        float novaPosicaoY = 31f; // Altura padrão do chão

        
        if (mapaAtual == MAPA_PRINCIPAL) {
            proximoArquivoMapa = "mapa-u.tmx";
            mapaAtual = MAPA_SUBTERRANEO;
            novaPosicaoX = 50f; // Posição que o mário inicia no mapa subterrâneo
        } else {
            proximoArquivoMapa = "mapa1.1.tmx";
            mapaAtual = MAPA_PRINCIPAL;
            novaPosicaoX = 3080f; // Posição X onde o mário vai sair no mapa principal
        }

        //libera a memória do mapa anterior
        if (jogo.map != null) {
            jogo.map.dispose();
        }
        if (jogo.mapRenderer != null) {
            jogo.mapRenderer.dispose();
        }

        // carrega o novo mapa
        jogo.map = new TmxMapLoader().load(proximoArquivoMapa);
        jogo.mapRenderer = new OrthogonalTiledMapRenderer(jogo.map);

        // atualiza as informações sobre tamanho dos mapas
        int tileWidth = jogo.map.getProperties().get("tilewidth", Integer.class);
        int mapTilesX = jogo.map.getProperties().get("width", Integer.class);
        jogo.mapWidth = tileWidth * mapTilesX;

        // Atualiza as referências da colisão
        TiledMapTileLayer novaCamadaColisao = (TiledMapTileLayer) jogo.map.getLayers().get(0);
        jogo.getGerenciadorColisao().setCoLayer(novaCamadaColisao);

        // atualiza o personagem e sua posição
        jogo.personagem.setCoLayer(novaCamadaColisao);
        jogo.personagem.setMapWidth(jogo.mapWidth);
        jogo.personagem.getVelocidade().set(0, 0);
        jogo.personagem.setPosition(novaPosicaoX, novaPosicaoY);
    }

    public void resetarParaMapaPrincipal() {
        this.mapaAtual = MAPA_SUBTERRANEO;
        alternarMapa();
    }

    public int getMapaAtual() {
        return mapaAtual;
    }
}