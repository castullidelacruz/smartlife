package org.smartlife;

public class Comercio implements Plan {
  private Double precioBase;
  private Double adicional;

  public Comercio(Double precioBase, Double adicional) {
    this.precioBase = precioBase;
    this.adicional = adicional;
  }

  @Override
  public Double obtenerPrecio(Integer cantDispositivos) {
    return precioBase + this.calcularAdicional(cantDispositivos);
  }

  private Double calcularAdicional(Integer cantDispositivos) {
    return cantDispositivos * adicional;
  }
}
