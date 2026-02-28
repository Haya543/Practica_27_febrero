package com.tolkien.juego;

public class ViajeAnillo {
    private double vulnerabilidad;
    private double pesoAniallo;
    private double distancia;
    public static final double CONSTANTE_MALDICION = 8.54e4;
    private double Corrupcion;

    public ViajeAnillo(double vulnerabilidad, double pesoAniallo, double distancia) {
        setValores(vulnerabilidad, pesoAniallo, distancia);
    }

    public void setValores(double vulnerabilidad, double pesoAniallo, double distancia) {
        if(vulnerabilidad > 0){
            this.vulnerabilidad = vulnerabilidad;
        }
        else{
            this.vulnerabilidad = 1;
        }
        if(pesoAniallo > 0){
            this.pesoAniallo = pesoAniallo;
        }
        else{
            this.pesoAniallo = 1;
        }
        if(distancia > 0){
            this.distancia = distancia;
        }
        else{
            this.distancia = 1;
        }

        this.calcularCorrupcion();
    }

    public double getCorrupcion() {
        return Corrupcion;
    }

    private void calcularCorrupcion(){
        this.Corrupcion = CONSTANTE_MALDICION * ((this.vulnerabilidad*this.pesoAniallo) / Math.pow(this.distancia,2));
    }

    @Override
    public String toString() {
        return "Calculo de corrupcion|" +
                "vulnerabilidad= " + this.vulnerabilidad +
                ", pesoAniallo= " + this.pesoAniallo +
                ", distancia= " + this.distancia +
                ", -> Nivel de corrupcion= " + getCorrupcion();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ViajeAnillo that = (ViajeAnillo) o;
        return Double.compare(vulnerabilidad, that.vulnerabilidad) == 0 && Double.compare(pesoAniallo, that.pesoAniallo) == 0 && Double.compare(distancia, that.distancia) == 0;
    }
}
