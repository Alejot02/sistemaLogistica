package com.example;

public class CamionDeReparto extends Transporte {
  private boolean tieneRefrigeracion;

  public CamionDeReparto(String idTransporte, double combustible, double capacidadCarga, boolean tieneRefrigeracion) {
    super(idTransporte, combustible, capacidadCarga);
    this.tieneRefrigeracion = tieneRefrigeracion;
  }
  
  @Override
  public void viajar(int distancia) {
    if (this.tieneRefrigeracion) {
      double consumo = distancia / 10;
      this.restarCombustible(consumo * 2);

      System.out.println("Al viajar " + distancia + "km se ha consumido " + (distancia / 10) * 2 + " de combustible con refrigeración");
    } else {
      super.viajar(distancia);
    }
  }

}
