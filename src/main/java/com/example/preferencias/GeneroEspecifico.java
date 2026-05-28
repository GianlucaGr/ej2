package com.example.preferencias;

import com.example.videojuegos.IVideojuego;

public class GeneroEspecifico implements IPreferencias {

    public GeneroEspecifico() {
    }

    @Override
    public Boolean leInteresa(IVideojuego juego) {
        return juego.getGenero().equals("Accion")
            || juego.getGenero().equals("Aventura")
            || juego.getGenero().equals("Deportes");
    }

}
