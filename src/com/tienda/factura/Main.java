package com.tienda.factura;

public class Main {
    public static void main(String[] args) {

        // --- Simular registro de un pedido ---
        Pedido pedido = new Pedido("Ana Torres", 250.00);
        pedido.validar();

        // --- HU1: Generar factura al finalizar el pedido ---
        System.out.println("\n=== Generando Factura Electrónica ===");

        if (pedido.isValidado()) {
            // El sistema solo conoce FacturaService (la interfaz moderna)
            // No sabe nada de LegacyBillingSystem
            FacturaService facturaService = new FacturaAdapter();

            boolean exito = facturaService.emitirFactura(
                    pedido.getCliente(),
                    pedido.getMonto()
            );

            if (exito) {
                System.out.println("[Sistema] ✔ Factura generada exitosamente.");
            } else {
                System.out.println("[Sistema] ✘ Error al generar la factura.");
            }

            // --- HU2: Confirmar estado de la factura ---
            System.out.println("\n=== Estado de la Factura ===");
            String estado = facturaService.obtenerEstadoFactura();
            System.out.println("[Sistema] " + estado);

        } else {
            System.out.println("[Sistema] ✘ El pedido no está validado. No se emite factura.");
        }
    }
}
