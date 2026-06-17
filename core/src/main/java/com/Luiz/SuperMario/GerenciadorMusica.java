package com.Luiz.SuperMario;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;

public class GerenciadorMusica {

    private Music musica;

    public GerenciadorMusica(String arquivo) {
        musica = Gdx.audio.newMusic(Gdx.files.internal(arquivo));
    }

    public void tocar() {
        musica.setLooping(true); // repete infinitamente até acabar a aplicação 
        musica.play();
    }

    public void pausar() {
        musica.pause();
    }

    public void parar() {
        musica.stop();
    }

    public void setVolume(float volume) {
        musica.setVolume(volume); // 0.0 a 1.0
    }

    public void dispose() {
        musica.dispose();
    }
}