package com.example.decoradores;

import com.example.videojuegos.IVideojuego;

public abstract class Mejora implements IVideojuego{

    protected IVideojuego videojuego;
    
    public Mejora(IVideojuego videojuego) {
        this.videojuego = videojuego;
    }

    @Override
    public String getNombre() {
        return videojuego.getNombre();
    }

    @Override
    public String getDesarrollador() {
        return videojuego.getDesarrollador();
    }

    @Override
    public String getGenero() {
        return videojuego.getGenero();
    }

    @Override
    public Double getCalificacion() {
        return videojuego.getCalificacion();
    }

    @Override
    public Boolean esDeAltaCalidad() {
        return videojuego.esDeAltaCalidad();
    }

}
