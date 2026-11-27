public class ModuloFacturacion implements Observador {
    private int numeroComprobante;

    public ModuloFacturacion() {
        this.numeroComprobante = 1000;
    }

    @Override
    public void actualizar(String codigoProducto, String nombreProducto, String tipoMovimiento,
                           int cantidad, int stockActual, double precioUnitario) {
        if ("EGRESO_VENTA".equals(tipoMovimiento)) {
            numeroComprobante++;
            double total = cantidad * precioUnitario;
            System.out.println("[Modulo Facturacion] Comprobante #" + numeroComprobante
                    + " emitido -> " + cantidad + " x '" + nombreProducto + "' (" + codigoProducto
                    + ") | Total: $" + String.format("%.2f", total));
        } else {
            System.out.println("[Modulo Facturacion] Movimiento de tipo " + tipoMovimiento
                    + " registrado sin emision de factura comercial.");
        }
    }
}