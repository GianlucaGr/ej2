package com.example.decoradores;

import com.example.videojuegos.IVideojuego;

public class Expansion extends Mejora{

    public Expansion(IVideojuego videojuego) {
        super(videojuego);
    }

    @Override
    public Integer getAtractivo() {
        return videojuego.getAtractivo() + 300;
    }

}
