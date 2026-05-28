package com.example.preferencias;

import com.example.videojuegos.IVideojuego;

public class OpinionDeLaCritica implements IPreferencias{

    @Override
    public Boolean leInteresa(IVideojuego juego) {
        return juego.getCalificacion() > 7.0;
    }

}
