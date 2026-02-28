package com.netflix.catalogo;

import javax.swing.*;

public class TestNetflixGDT {
    public static void main(String[] args) {
        PeliculaGDT pelicula1 = new PeliculaGDT("Pinocho", 2022, 9.0);
        PeliculaGDT pelicula2 = new PeliculaGDT("El laberinto del Fauno", 2006, 9.5);
        PeliculaGDT pelicula3 = new PeliculaGDT("La forma del Agua", 2017, -2.0);

        System.out.println("Total de pelicula: " + PeliculaGDT.getContadorPeliculas());

        double promedio = pelicula1.calcularPromedio(pelicula2);
        System.out.println("Promedio entre p1 y p2: " + promedio);

        if (pelicula3.esAclamada()) {
            System.out.println("La Forma del Agua es aclamada.");
        } else {
            System.out.println("La Forma del Agua NO es aclamada.");
        }

        System.out.println(pelicula1);
        System.out.println(pelicula2);
        System.out.println(pelicula3);

        PeliculaGDT peliculaCopia = new PeliculaGDT("Pinocchio", 2022, 10.0);

        if (pelicula1.equals(peliculaCopia)) {
            System.out.println("Validación exitosa: p1 y pCopia representan la misma película en el catálogo.");
        }

    }
}