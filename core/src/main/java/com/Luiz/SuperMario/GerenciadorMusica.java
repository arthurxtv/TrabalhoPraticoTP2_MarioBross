package com.Luiz.SuperMario;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.utils.Timer;

public class GerenciadorMusica {

    private Music musica;

    public GerenciadorMusica(String arquivo) {
        musica = Gdx.audio.newMusic(Gdx.files.internal(arquivo));
    }

    public void tocar() {
        musica.setLooping(true);
        musica.play();
    }

    public void tocar(float segundos) {
        musica.setLooping(false);
        musica.play();

        Timer.schedule(new Timer.Task() {
            @Override
            public void run() {
                musica.stop();
            }
        }, segundos);
    }

    public void pausar() {
        musica.pause();
    }

    public void parar() {
        musica.stop();
    }

    public void setVolume(float volume) {
        musica.setVolume(volume);
    }

    public void dispose() {
        musica.dispose();
    }
}
