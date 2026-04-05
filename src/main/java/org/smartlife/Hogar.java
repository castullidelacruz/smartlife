package org.smartlife;

public class Hogar implements Plan {
  private Double precioBase;

  public Hogar(Double precioBase) {
    this.precioBase = precioBase;
  }

  @Override
  public Double obtenerPrecio(Integer cantDispositivos) {
    return precioBase;
  }
}
