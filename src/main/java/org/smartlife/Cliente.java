package org.smartlife;

import java.util.List;

public class Cliente {
  private Plan plan;
  private String tipo;
  private List<String> dispositivos;

  public Cliente(Plan plan, String tipo, List<String> dispositivos) {
    this.plan = plan;
    this.tipo = tipo;
    this.dispositivos = dispositivos;
  }

  private Integer cantDispositivos() {
    return dispositivos.size();
  }

  public Double calcularPrecioTotal() {
    return this.getPlan().obtenerPrecio(this.cantDispositivos());
  }

  public String getTipo() {
    return tipo;
  }

  public void setTipo(String tipo) {
    this.tipo = tipo;
  }

  public Plan getPlan() {
    return plan;
  }

  public void setPlan(Plan plan) {
    this.plan = plan;
  }

  public List<String> getDispositivos() {
    return dispositivos;
  }

  public void setDispositivos(List<String> dispositivos) {
    this.dispositivos = dispositivos;
  }
}
