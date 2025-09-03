import java.util.List;

// --- Entidad Pedido ---
class Pedido {
    private int idCliente;
    private String nombreCliente;
    private String direccionCliente;
    private List<Integer> idsProductos;
    private List<Integer> cantidades;
    private boolean descuento;
    private double porcentajeDescuento;
    private boolean envioExpress;

    public Pedido(int idCliente, String nombreCliente, String direccionCliente,
                  List<Integer> idsProductos, List<Integer> cantidades,
                  boolean descuento, double porcentajeDescuento,
                  boolean envioExpress) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.direccionCliente = direccionCliente;
        this.idsProductos = idsProductos;
        this.cantidades = cantidades;
        this.descuento = descuento;
        this.porcentajeDescuento = porcentajeDescuento;
        this.envioExpress = envioExpress;
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < idsProductos.size(); i++) {
            double precio = obtenerPrecioProducto(idsProductos.get(i));
            total += precio * cantidades.get(i);
        }
        if (descuento) {
            total -= total * porcentajeDescuento;
        }
        if (envioExpress) {
            total += 10.0;
        }
        return total;
    }

    private double obtenerPrecioProducto(int idProducto) {
        // Simulación de consulta a BD
        return idProducto * 10.0;
    }

    public String getNombreCliente() { return nombreCliente; }
    public String getDireccionCliente() { return direccionCliente; }
    public List<Integer> getIdsProductos() { return idsProductos; }
    public List<Integer> getCantidades() { return cantidades; }
}

// --- Interfaz Pago ---
interface ServicioPago {
    void procesarPago(double monto);
}

class PagoTarjeta implements ServicioPago {
    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando pago con tarjeta por $" + monto);
        // Lógica compleja de tarjeta...
    }
}

class PagoPayPal implements ServicioPago {
    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando pago con PayPal por $" + monto);
        // Lógica compleja de PayPal...
    }
}

// --- Inventario ---
class InventarioService {
    public void actualizarInventario(List<Integer> idsProductos, List<Integer> cantidades) {
        for (int i = 0; i < idsProductos.size(); i++) {
            System.out.println("Actualizando inventario: Producto " + idsProductos.get(i) +
                    ", reducido en " + cantidades.get(i) + " unidades");
        }
    }
}

// --- Notificador ---
class Notificador {
    public void enviarConfirmacion(String nombreCliente, String direccion, double total) {
        System.out.println("Enviando email a: " + nombreCliente);
        System.out.println("Dirección de envío: " + direccion);
        System.out.println("Total del pedido: $" + total);
    }
}

// --- ProcesadorPedidos ---
public class ProcesadorPedidos {
    private InventarioService inventarioService = new InventarioService();
    private Notificador notificador = new Notificador();

    public void procesarPedido(Pedido pedido, ServicioPago metodoPago) {
        double total = pedido.calcularTotal();
        metodoPago.procesarPago(total);
        notificador.enviarConfirmacion(pedido.getNombreCliente(), pedido.getDireccionCliente(), total);
        inventarioService.actualizarInventario(pedido.getIdsProductos(), pedido.getCantidades());
    }

    // --- Método main de prueba ---
    public static void main(String[] args) {
        Pedido pedido = new Pedido(
                1, "Ana López", "Calle Falsa 123",
                List.of(1, 2, 3), List.of(2, 1, 5),
                true, 0.1, true
        );

        ProcesadorPedidos procesador = new ProcesadorPedidos();
        procesador.procesarPedido(pedido, new PagoTarjeta());
        System.out.println("-----");
        procesador.procesarPedido(pedido, new PagoPayPal());
    }
}
