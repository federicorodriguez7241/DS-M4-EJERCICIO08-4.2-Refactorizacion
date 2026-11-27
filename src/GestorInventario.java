public class GestorInventario {
    private final String nombreDeposito;

    public GestorInventario(String nombreDeposito) {
        this.nombreDeposito = nombreDeposito;
    }

    public void procesarVenta(ProductoInventario producto, int cantidad) {
        if (producto == null) {
            return;
        }
        System.out.println("--- Deposito: " + nombreDeposito + " | Procesando salida de mercaderia ---");
        producto.retirarStock(cantidad);
    }

    public void procesarIngresoMercaderia(ProductoInventario producto, int cantidad) {
        if (producto == null) {
            return;
        }
        System.out.println("--- Deposito: " + nombreDeposito + " | Procesando entrada de mercaderia ---");
        producto.ingresarStock(cantidad);
    }
}