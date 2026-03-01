package com.example;

public class BuqueCarga extends Transporte{
  private int cantidadContenedores;

  public BuqueCarga(String idTransporte, double combustible, double capacidadCarga, int  cantidadContenedores) {
    super(idTransporte, combustible, capacidadCarga);
    this.cantidadContenedores = cantidadContenedores;
  }

  public void atracarEnPuerto() {
    System.out.println("El Buque de carga con ID: " + this.getIdTransporte() + "ya está listo para la descarga");
  }

  public void mostrarDatos() {
    System.out.println("ID: " + this.getIdTransporte());
    System.out.println("Capacidad: " + this.getCapacidadCarga());
    System.out.println("Combustible: " + this.getCombustible());
    System.out.println("Costo de Viaje: " + this.cantidadContenedores * 2 + " USD");
  }
}
