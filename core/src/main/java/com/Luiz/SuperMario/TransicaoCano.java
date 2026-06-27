package com.Luiz.SuperMario;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.video.VideoPlayer;
import com.badlogic.gdx.video.VideoPlayerCreator;

public class TransicaoCano {

    private static final String NORMAL = "NORMAL";
    private static final String DESCIDA = "DESCIDA";
    private static final String VIDEO = "VIDEO";
    private static final String TROCANDO_MAPA = "TROCANDO_MAPA";

    private String estado = NORMAL;

    private Personagem personagem;
    private GerenciadorMapas gerenciadorMapas;
    private GerenciadorMusica musica; 

    private float velocidadeSubida = 60f;
    private float descida = 32f;
    private float yInicial;

    private VideoPlayer videoMeme;
    private FileHandle arquivoVideo;

    public TransicaoCano(Personagem personagem, GerenciadorMapas gerenciadorMapas, GerenciadorMusica musica) {
        this.personagem = personagem;
        this.gerenciadorMapas = gerenciadorMapas;
        this.musica = musica; 
        this.videoMeme = VideoPlayerCreator.createVideoPlayer();
    }

    public boolean emTransicao() {
        return !estado.equals(NORMAL); 
    }

    public void iniciarTransicao(String caminhoVideo) {
        if (!estado.equals(NORMAL)) return; 

        estado = DESCIDA; 
        yInicial = personagem.getY();
        arquivoVideo = Gdx.files.internal(caminhoVideo);
    }

    public void update(float delta) {
        switch (estado) {
            case DESCIDA: 
                personagem.setY(personagem.getY() - velocidadeSubida * delta); 
                if (personagem.getY() <= yInicial - descida) { 
                    iniciarVideo();
                }
                break;

            case VIDEO: 
                videoMeme.update();
                if (!videoMeme.isPlaying()) {
                    estado = TROCANDO_MAPA; 
                }
                break;

            case TROCANDO_MAPA: 
                gerenciadorMapas.alternarMapa();
                videoMeme.dispose();
                musica.tocar(); 
                estado = NORMAL; 
                break;

            case NORMAL: 
            default:
                break;
        }
    }

    private void iniciarVideo() {
        musica.parar(); 
        try {
            videoMeme.play(arquivoVideo);
            estado = VIDEO; 
        } catch (Exception e) {
            Gdx.app.error("TransicaoCano", "Erro ao abrir vídeo", e);
            estado = TROCANDO_MAPA; 
        }
    }

    public void render(SpriteBatch batch) {
        if (estado.equals(VIDEO)) { 
            if (videoMeme.getTexture() != null) {
                batch.begin();
                batch.draw(videoMeme.getTexture(), 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
                batch.end();
            }
        }
    }
}