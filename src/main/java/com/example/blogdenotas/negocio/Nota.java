package com.example.blogdenotas.negocio;

import java.time.LocalDate;

public class Nota {
    private int id;
    private String titulo;
    private String contenido;
    private LocalDate fecha;

    public Nota(int id, String titulo, String contenido, LocalDate fecha) {
        this.id = id;
        this.titulo = titulo;
        this.contenido = contenido;
        this.fecha = fecha;
    }

    // getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    // utilidad para mostrar fecha como String en la tabla
    public String getFechaString() {
        return fecha != null ? fecha.toString() : "";
    }

    @Override
    public String toString() {
        return titulo;
    }
}
