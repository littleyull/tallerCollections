package factura;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class FacturaRepository {
    private Map<String, Detalle> detalles;

    public FacturaRepository() {
        this.detalles = new LinkedHashMap<>();
    }

    public void agregarProducto(String codigo, Detalle detalle) {
        if (detalles.containsKey(codigo)) {
            // Si ya existe, sumamos cantidades
            detalles.get(codigo).agregarCantidad(detalle.getCantidad());
        } else {
            detalles.put(codigo, detalle);
        }
    }

    public Collection<Detalle> obtenerDetalles() {
        return detalles.values();
    }
}

