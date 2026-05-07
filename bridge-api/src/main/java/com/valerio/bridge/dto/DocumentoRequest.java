package com.valerio.bridge.dto;

public class DocumentoRequest {
    private String tipo;
    private String formato;
    private String cliente;
    private double valor;

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getFormato() { return formato; }
    public void setFormato(String formato) { this.formato = formato; }
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
}