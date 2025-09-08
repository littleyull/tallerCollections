package tarifas;

import java.math.BigDecimal;
import java.util.Map;
import java.util.TreeMap;

public class CalculadoraTarifas {
    private TreeMap<Integer, BigDecimal> tramos;

    public CalculadoraTarifas() {
        this.tramos = new TreeMap<>();
    }

    // Agregar un tramo (peso mínimo -> tarifa)
    public void agregarTramo(int pesoMinimo, BigDecimal tarifa) {
        tramos.put(pesoMinimo, tarifa);
        System.out.println("Tramo agregado: desde " + pesoMinimo + " kg -> " + tarifa);
    }

    // Calcular tarifa aplicable a un peso
    public BigDecimal calcularTarifa(int pesoVehiculo) {
        Map.Entry<Integer, BigDecimal> tramo = tramos.floorEntry(pesoVehiculo);
        if (tramo != null) {
            return tramo.getValue();
        } else {
            throw new IllegalArgumentException("No hay tramo definido para peso: " + pesoVehiculo);
        }
    }

    // Mostrar todos los tramos
    public void mostrarTramos() {
        System.out.println("=== Tramos de tarifa ===");
        for (Map.Entry<Integer, BigDecimal> entry : tramos.entrySet()) {
            System.out.println("Desde " + entry.getKey() + " kg -> " + entry.getValue());
        }
    }
}

