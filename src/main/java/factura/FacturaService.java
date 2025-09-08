package factura;

public class FacturaService {
    private FacturaRepository repository;
    private static final double IVA = 0.19; // 19%

    public FacturaService(FacturaRepository repository) {
        this.repository = repository;
    }

    public void escanearProducto(String codigo, String nombre, double precio, int cantidad) {
        repository.agregarProducto(codigo, new Detalle(nombre, precio, cantidad));
        System.out.println("Escaneado: " + nombre + " x" + cantidad);
    }

    public void imprimirFactura() {
        double subtotal = 0.0;

        System.out.println("===== FACTURA =====");
        for (Detalle d : repository.obtenerDetalles()) {
            System.out.println(d);
            subtotal += d.getSubtotal();
        }

        double iva = subtotal * IVA;
        double total = subtotal + iva;

        System.out.println("-------------------");
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("IVA (19%): $" + iva);
        System.out.println("TOTAL: $" + total);
    }
}

