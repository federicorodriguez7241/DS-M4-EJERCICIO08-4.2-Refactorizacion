import java.util.ArrayList;
import java.util.List;

public class ProductoInventario implements SujetoObservable {
    private final String codigo;
    private final String nombre;
    private final double precioUnitario;
    private int stockActual;
    private String ultimoMovimiento;
    private int ultimaCantidad;
    private final List<Observador> observadores;

    public ProductoInventario(String codigo, String nombre, double precioUnitario, int stockInicial) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioUnitario = Math.max(0.0, precioUnitario);
        this.stockActual = Math.max(0, stockInicial);
        this.ultimoMovimiento = "SIN_MOVIMIENTOS";
        this.ultimaCantidad = 0;
        this.observadores = new ArrayList<>();
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecioUnitario() { return precioUnitario; }
    public int getStockActual() { return stockActual; }

    @Override
    public void registrarObservador(Observador observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    @Override
    public void eliminarObservador(Observador observador) {
        if (observador != null) {
            observadores.remove(observador);
        }
    }

    @Override
    public void notificarObservadores() {
        List<Observador> copiaSegura = new ArrayList<>(observadores);
        for (Observador oyente : copiaSegura) {
            oyente.actualizar(codigo, nombre, ultimoMovimiento, ultimaCantidad, stockActual, precioUnitario);
        }
    }

    public void ingresarStock(int cantidad) {
        if (cantidad <= 0) {
            return;
        }
        this.stockActual += cantidad;
        this.ultimoMovimiento = "INGRESO";
        this.ultimaCantidad = cantidad;

        System.out.println("\n[Inventario - " + codigo + "] Ingreso de +" + cantidad + " u. de '"
                + nombre + "' | Stock actual: " + stockActual);
        notificarObservadores();
    }

    public void retirarStock(int cantidad) {
        if (cantidad <= 0) {
            return;
        }
        if (cantidad > this.stockActual) {
            System.out.println("\n[Inventario - " + codigo + "] Operacion rechazada para '" + nombre
                    + "': stock insuficiente (disponible: " + stockActual + ").");
            return;
        }

        this.stockActual -= cantidad;
        this.ultimoMovimiento = "EGRESO_VENTA";
        this.ultimaCantidad = cantidad;

        System.out.println("\n[Inventario - " + codigo + "] Egreso de -" + cantidad + " u. de '"
                + nombre + "' | Stock actual: " + stockActual);
        notificarObservadores();
    }
}
