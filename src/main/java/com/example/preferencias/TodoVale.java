package com.example.preferencias;

import com.example.videojuegos.IVideojuego;

public class TodoVale implements IPreferencias {
    
    public TodoVale() {
    }

    @Override
    public Boolean leInteresa(IVideojuego juego) {
        return Boolean.TRUE;
    }

}
