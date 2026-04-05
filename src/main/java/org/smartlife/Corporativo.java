package org.smartlife;

public class Corporativo implements Plan{
  private Double precioBase;
  private Double porcentajeDescuento;

  public Corporativo(Double precioBase, Double porcentajeDescuento) {
    this.precioBase = precioBase;
    this.porcentajeDescuento = porcentajeDescuento;
  }

  @Override
  public Double obtenerPrecio(Integer cantDispositivos) {
    return precioBase - this.aDescontar();
  }

  private Double aDescontar() {
    return precioBase * (porcentajeDescuento / 100);
  }
}
