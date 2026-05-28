package com.example.videojuegos;

public class Videojuego implements IVideojuego{
    private String nombre;
    private String desarrollador;
    private String genero;
    private Double calificacion;
    private Integer atractivo;

    

    public Videojuego(String nombre, String desarrollador, String genero, Double calificacion, Integer atractivo) {
        this.nombre = nombre;
        this.desarrollador = desarrollador;
        this.genero = genero;
        this.calificacion = calificacion;
        this.atractivo = atractivo;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public String getDesarrollador() {
        return desarrollador;
    }

    @Override
    public String getGenero() {
        return genero;
    }

    @Override
    public Double getCalificacion() {
        return calificacion;
    }

    @Override
    public Boolean esDeAltaCalidad() {
        return calificacion > 8.0;
    }

    @Override
    public Integer getAtractivo() {
        return atractivo;
    }

}
