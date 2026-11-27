public class ModuloEstadisticas implements Observador {
    private int totalUnidadesVendidas;
    private int totalUnidadesIngresadas;

    public ModuloEstadisticas() {
        this.totalUnidadesVendidas = 0;
        this.totalUnidadesIngresadas = 0;
    }

    @Override
    public void actualizar(String codigoProducto, String nombreProducto, String tipoMovimiento,
                           int cantidad, int stockActual, double precioUnitario) {
        if ("EGRESO_VENTA".equals(tipoMovimiento)) {
            totalUnidadesVendidas += cantidad;
        } else if ("INGRESO".equals(tipoMovimiento)) {
            totalUnidadesIngresadas += cantidad;
        }

        System.out.println("[Modulo Estadisticas] Flujo acumulado -> Unidades ingresadas: "
                + totalUnidadesIngresadas + " | Unidades vendidas: " + totalUnidadesVendidas);
    }
}