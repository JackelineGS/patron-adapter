package com.tienda.factura;

// Clase del proveedor externo - API antigua, no podemos modificarla
public class LegacyBillingSystem {

    private String ultimoEstado;

    // Nombre incompatible, recibe datos de forma distinta
    public void generarComprobanteElectronico(String datosCliente, int centavos) {
        System.out.println("[LegacyBillingSystem] Procesando comprobante...");
        System.out.println("[LegacyBillingSystem] Cliente (raw): " + datosCliente);
        System.out.println("[LegacyBillingSystem] Monto en centavos: " + centavos);
        this.ultimoEstado = "COMP-OK:" + datosCliente + ":" + centavos;
    }

    // Retorna un string crudo con formato propio del sistema legado
    public String fetchUltimoRegistro() {
        return ultimoEstado;
    }
}