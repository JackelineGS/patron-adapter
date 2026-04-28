package com.tienda.factura;

// Adapter: implementa la interfaz moderna PERO usa internamente el sistema legado
public class FacturaAdapter implements FacturaService {

    private LegacyBillingSystem legacySystem;
    private String estadoFactura;

    public FacturaAdapter() {
        // Composición: contiene al objeto legado
        this.legacySystem = new LegacyBillingSystem();
    }

    @Override
    public boolean emitirFactura(String nombreCliente, double monto) {
        try {
            System.out.println("[Adapter] Traduciendo llamada al sistema legado...");

            // ADAPTACIÓN 1: double → int (convertir soles a centavos)
            int centavos = (int)(monto * 100);

            // ADAPTACIÓN 2: formato del nombre para el sistema legado
            String datosCliente = "CLI::" + nombreCliente.toUpperCase();

            // Delegar al sistema legado con los datos ya adaptados
            legacySystem.generarComprobanteElectronico(datosCliente, centavos);

            this.estadoFactura = "EXITOSO";
            return true;

        } catch (Exception e) {
            this.estadoFactura = "ERROR: " + e.getMessage();
            return false;
        }
    }

    @Override
    public String obtenerEstadoFactura() {
        String rawEstado = legacySystem.fetchUltimoRegistro();

        if (rawEstado != null && rawEstado.startsWith("COMP-OK:")) {
            // Eliminar el prefijo "COMP-OK:" y luego separar por "::"
            // rawEstado → "COMP-OK:CLI::ANA TORRES:25000"
            String sinPrefijo = rawEstado.replace("COMP-OK:CLI::", "");
            // sinPrefijo → "ANA TORRES:25000"

            // Separar por el ÚLTIMO ":" para obtener nombre y monto
            int ultimoDos = sinPrefijo.lastIndexOf(":");
            String cliente = sinPrefijo.substring(0, ultimoDos);       // "ANA TORRES"
            String centavosStr = sinPrefijo.substring(ultimoDos + 1);  // "25000"

            double monto = Integer.parseInt(centavosStr) / 100.0;

            return "Factura emitida correctamente | Cliente: "
                    + cliente + " | Monto: S/. " + monto;
        }

        return "Estado desconocido o error en la factura.";
    }
}