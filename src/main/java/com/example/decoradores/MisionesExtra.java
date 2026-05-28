package com.example.decoradores;

import com.example.videojuegos.IVideojuego;

public class MisionesExtra extends Mejora{

    public MisionesExtra(IVideojuego videojuego) {
        super(videojuego);
    }

    @Override
    public Integer getAtractivo() {
        return videojuego.getAtractivo() + 100;
    }

}
