package com.netflix.catalogo;

import java.util.Objects;

public class PeliculaGDT {
    private String titulo;
    private int anioEstreno;
    private double calificacion;
    public final static String DIRECTOR = "Guillermo del Toro";
    private final int idPelicula;
    private static int contadorPeliculas = 0;


    public PeliculaGDT(String titulo, int anioEstreno, double calificacion) {
        this.titulo = titulo;
        this.anioEstreno = anioEstreno;
        this.idPelicula = contadorPeliculas;
        contadorPeliculas++;
        setCalificacion(calificacion);
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnioEstreno() {
        return anioEstreno;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public int getIdPelicula() {
        return idPelicula;
    }

    public void setCalificacion(double calificacion) {
        if(calificacion >= 0 && calificacion <= 10){
            this.calificacion = calificacion;
        }
        else {
            this.calificacion = 5.0;
        }
    }

    public boolean esAclamada(){
        if(this.calificacion >= 8.5){
            return true;
        }
        else {
            return false;
        }
    }

    public double calcularPromedio(PeliculaGDT otra){
        return (this.calificacion + otra.calificacion) / 2;
    }

    public static int getContadorPeliculas(){
        return contadorPeliculas;
    }

    @Override
    public String toString() {
        return "Película [ID: " + idPelicula + "] - " + titulo +
                " (" + anioEstreno + ") | Dir: " + DIRECTOR +
                " | Calificación: " + calificacion;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PeliculaGDT that = (PeliculaGDT) o;
        return anioEstreno == that.anioEstreno && Objects.equals(titulo, that.titulo);
    }
}
