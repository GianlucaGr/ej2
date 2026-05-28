package com.example.preferencias;

import java.util.ArrayList;
import java.util.List;

import com.example.videojuegos.IVideojuego;

public class DesarrolladorFavorito implements IPreferencias {

    private List<String> desarrolladoresFavoritos = new ArrayList<>();

    @Override
    public Boolean leInteresa(IVideojuego juego) {
        return desarrolladoresFavoritos.contains(juego.getDesarrollador()); 
    }

    public void agregarDesarrollador(String nombre){
        desarrolladoresFavoritos.add(nombre);
    }

}
