package factura;

public class Main {
    public static void main(String[] args) {
        FacturaRepository repo = new FacturaRepository();
        FacturaService service = new FacturaService(repo);

        // Escanear productos
        service.escanearProducto("A001", "Leche", 4000, 2);
        service.escanearProducto("A002", "Pan", 1500, 1);
        service.escanearProducto("A003", "Huevos", 12000, 1);
        service.escanearProducto("A002", "Pan", 1500, 2); // mismo código, aumenta cantidad

        // Imprimir factura
        service.imprimirFactura();
    }
}

