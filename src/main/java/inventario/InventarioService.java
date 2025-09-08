package inventario;

import java.util.ArrayList;
import java.util.List;

public class InventarioService {
    private InventarioRepository repository;

    public InventarioService(InventarioRepository repository) {
        this.repository = repository;
    }

    public void registrarProducto(Producto producto) {
        repository.agregarProducto(producto);
        System.out.println("Producto agregado: " + producto);
    }

    public void actualizarStock(String codigo, int nuevoStock) {
        Producto p = repository.buscarPorCodigo(codigo);
        if (p != null) {
            p.setStock(nuevoStock);
            System.out.println("Stock actualizado: " + p);
        } else {
            System.out.println("No se encontró producto con código: " + codigo);
        }
    }

    public void consultarPrecio(String codigo) {
        Producto p = repository.buscarPorCodigo(codigo);
        if (p != null) {
            System.out.println("Precio de " + p.getNombre() + ": $" + p.getPrecio());
        } else {
            System.out.println("No se encontró producto con código: " + codigo);
        }
    }

    public void listarFaltantes() {
        List<Producto> faltantes = new ArrayList<>();
        for (Producto p : repository.obtenerTodos()) {
            if (p.getStock() == 0) {
                faltantes.add(p);
            }
        }

        if (faltantes.isEmpty()) {
            System.out.println("No hay productos faltantes.");
        } else {
            System.out.println("Productos faltantes:");
            for (Producto p : faltantes) {
                System.out.println(" - " + p);
            }
        }
    }
}

