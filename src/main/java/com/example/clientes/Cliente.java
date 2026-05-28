package com.example.clientes;

import java.util.ArrayList;
import java.util.List;

import com.example.preferencias.IPreferencias;
import com.example.preferencias.TodoVale;
import com.example.videojuegos.IVideojuego;

public class Cliente {
    private final Integer id;
    private IPreferencias preferencia = new TodoVale();
    private List<IVideojuego> videojuegosRecomendados = new ArrayList<>();

    public Cliente(Integer id) {
        this.id = id;
    }

    public void agregarJuego(IVideojuego juego){
        videojuegosRecomendados.add(juego);
    }
}
