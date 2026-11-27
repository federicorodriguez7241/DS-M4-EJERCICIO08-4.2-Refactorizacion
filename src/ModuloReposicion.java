public class ModuloReposicion implements Observador {
    private final int puntoPedido;

    public ModuloReposicion(int puntoPedido) {
        this.puntoPedido = puntoPedido;
    }

    @Override
    public void actualizar(String codigoProducto, String nombreProducto, String tipoMovimiento,
                           int cantidad, int stockActual, double precioUnitario) {
        if (stockActual <= puntoPedido) {
            System.out.println("[Modulo Reposicion] ALERTA: '" + nombreProducto + "' (" + codigoProducto
                    + ") alcanzo stock critico (" + stockActual + " u.). Solicitando reposicion a proveedores.");
        }
    }
}