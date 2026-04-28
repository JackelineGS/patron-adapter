package com.tienda.factura;

public class Pedido {
    private String cliente;
    private double monto;
    private boolean validado;

    public Pedido(String cliente, double monto) {
        this.cliente = cliente;
        this.monto = monto;
        this.validado = false;
    }

    public void validar() {
        // Referencial: en un sistema real aquí irían validaciones
        System.out.println("[Pedido] Validando pedido de " + cliente + "...");
        this.validado = true;
        System.out.println("[Pedido] Pedido validado correctamente.");
    }

    public boolean isValidado() { return validado; }
    public String getCliente()  { return cliente; }
    public double getMonto()    { return monto; }
}
