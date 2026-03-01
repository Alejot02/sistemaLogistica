package com.example;

public class Transporte {
  private String idTransporte;
  private double combustible;
  private double capacidadCarga;

  public Transporte(String idTransporte, double combustible, double capacidadCarga) {
    this.idTransporte = idTransporte;
    this.combustible = combustible;
    this.capacidadCarga = capacidadCarga;
  }

  public String getIdTransporte() {
    return idTransporte;
  }

  public void setIdTransporte(String idTransporte) {
    this.idTransporte = idTransporte;
  }

  public double getCombustible() {
    return combustible;
  }

  public void setCombustible(double combustible) {
    if (combustible < 0) {
      this.combustible = 0;
    } else if (combustible > 100) {
      this.combustible += 100;
    } else {
      this.combustible += combustible;
    }
  }

  public void restarCombustible(double combustible) {
    if (combustible > this.combustible) {
      this.combustible = 0;
    } else if (combustible < 0) {
      this.combustible -= 0;
    } else {
      this.combustible -= combustible;
    }
  }

  public double getCapacidadCarga() {
    return capacidadCarga;
  }

  public void setCapacidadCarga(double capacidadCarga) {
    if (capacidadCarga < 0) {
      System.out.println("Error, la capacidad de carga debe ser mayor que 0");
    } else {
      this.capacidadCarga = capacidadCarga;
    }
  }

  public void viajar(int distancia) {
    double consumo = distancia / 10;
    this.combustible -= consumo;

    if (this.combustible < 0) {
      this.combustible = 0;
    }

    System.out.println("Al viajar " + distancia + "km se ha consumido " + distancia / 10 + " de combustible");
  }

  

}
