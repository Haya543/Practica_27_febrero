package com.tolkien.juego;

public class TestViajeAnillo {
    public static void main(String[] args) {
        ViajeAnillo corrupcionFrodo = new ViajeAnillo(5.5, 10.0, 1.5e3);

        double corrupcionCalculada = corrupcionFrodo.getCorrupcion();
        System.out.printf(" El nivel de corrupción sobre Frodo a esta distancia es de %.2e puntos.\n"
                , corrupcionCalculada);

        ViajeAnillo corrupcionSam = new ViajeAnillo(2.0, 10.0, 5.0e1);
        double corrupcionCalculada2 = corrupcionSam.getCorrupcion();
        System.out.printf(" El nivel de corrupción sobre Sam a esta distancia es de %.2e puntos.\n"
                , corrupcionCalculada2);

        System.out.println(corrupcionFrodo);

    }

}
