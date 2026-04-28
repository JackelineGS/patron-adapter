package com.tienda.factura;

// Interfaz que el sistema de pedidos conoce y espera usar
public interface FacturaService {
    boolean emitirFactura(String nombreCliente, double monto);
    String obtenerEstadoFactura();
}


