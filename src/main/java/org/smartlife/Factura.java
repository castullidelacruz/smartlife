package org.smartlife;

public class Factura {
  private Cliente cliente;

  public Factura(Cliente cliente) {
    this.cliente = cliente;
  }

  public Cliente getCliente() {
    return cliente;
  }

  public Double calcularMonto() {
    return this.getCliente().calcularPrecioTotal();
  }
}
