public interface Observador {
    void actualizar(String codigoProducto, String nombreProducto, String tipoMovimiento,
                    int cantidad, int stockActual, double precioUnitario);
}