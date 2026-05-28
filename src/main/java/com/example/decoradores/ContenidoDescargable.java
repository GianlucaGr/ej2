package com.example.decoradores;

import com.example.videojuegos.IVideojuego;

public class ContenidoDescargable extends Mejora{

    public ContenidoDescargable(IVideojuego videojuego) {
        super(videojuego);
    }

    @Override
    public Integer getAtractivo() {
        return videojuego.getAtractivo() + 200;
    }

}
