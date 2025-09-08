package inventario;

public class Main {
    public static void main(String[] args) {
        InventarioRepository repo = new InventarioRepository();
        InventarioService service = new InventarioService(repo);

        // Registrar productos
        service.registrarProducto(new Producto("P001", "Martillo", 25000, 10));
        service.registrarProducto(new Producto("P002", "Destornillador", 8000, 0));
        service.registrarProducto(new Producto("P003", "Taladro", 120000, 5));

        // Consultar precio
        service.consultarPrecio("P003");

        // Actualizar stock
        service.actualizarStock("P002", 15);

        // Listar faltantes
        service.listarFaltantes();

        // Verificar un código inexistente
        service.consultarPrecio("P999");
    }
}

