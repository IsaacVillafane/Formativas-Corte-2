package com.example.formativastwo;

public class Equipo {
    private String nombre;
    private String estadio;
    private int imagen;
    private String descripcion;

    public Equipo(String nombre, String estadio, int imagenUrl, String descripcion) {
        this.nombre = nombre;
        this.estadio = estadio;
        this.imagen = imagenUrl;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEstadio() {
        return estadio;
    }

    public int getImagen() {
        return imagen;
    }

    public String getDescripcion() {
        return descripcion;
    }
}

