package inventario;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class InventarioRepository {
    private Map<String, Producto> productos;

    public InventarioRepository() {
        this.productos = new HashMap<>();
    }

    public void agregarProducto(Producto producto) {
        productos.put(producto.getCodigo(), producto);
    }

    public Producto buscarPorCodigo(String codigo) {
        return productos.get(codigo);
    }

    public Collection<Producto> obtenerTodos() {
        return productos.values();
    }
}

