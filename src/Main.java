public class Main {
    public static void main(String[] args) {

        GestorInventario gestor = new GestorInventario("Deposito Central Mendoza");

        // creamos los productos del inventario
        ProductoInventario monitor = new ProductoInventario("MON-240", "Monitor IPS 24 Pulgadas", 280000.00, 12);
        ProductoInventario discoSsd = new ProductoInventario("SSD-1TB", "Disco Solido NVMe 1TB", 95000.00, 20);

        // instanciamos los modulos externos independientes
        Observador facturacion = new ModuloFacturacion();
        Observador estadisticas = new ModuloEstadisticas();
        Observador reposicion = new ModuloReposicion(5);

        // inversion de control: vinculamos los observadores desde afuera
        monitor.registrarObservador(facturacion);
        monitor.registrarObservador(estadisticas);
        monitor.registrarObservador(reposicion);

        discoSsd.registrarObservador(facturacion);
        discoSsd.registrarObservador(estadisticas);

        // 1. Operaciones de negocio sin acoplamiento directo a los receptores
        gestor.procesarVenta(monitor, 4);
        gestor.procesarVenta(monitor, 5); // deja 3 unidades y dispara alerta de reposicion
        gestor.procesarIngresoMercaderia(discoSsd, 10);

        // 2. Desuscribimos dinamicamente el modulo de facturacion para el disco SSD
        System.out.println("\n--- Desvinculando Modulo de Facturacion en SSD-1TB ---");
        discoSsd.eliminarObservador(facturacion);
        gestor.procesarVenta(discoSsd, 6);
    }
}