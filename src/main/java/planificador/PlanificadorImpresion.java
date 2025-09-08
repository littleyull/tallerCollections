package planificador;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.PriorityQueue;

public class PlanificadorImpresion {
    private PriorityQueue<Trabajo> cola;

    public PlanificadorImpresion() {
        this.cola = new PriorityQueue<>(
                Comparator.comparingInt(Trabajo::getTamano)
                        .thenComparing(Trabajo::getTimestamp)
        );
    }

    public void agregarTrabajo(String nombre, int tamano) {
        Trabajo trabajo = new Trabajo(nombre, tamano, LocalDateTime.now());
        cola.add(trabajo);
        System.out.println("Agregado: " + trabajo);
    }

    public void procesarTrabajos() {
        System.out.println("=== INICIANDO PROCESO DE IMPRESIÓN ===");
        while (!cola.isEmpty()) {
            Trabajo t = cola.poll();
            System.out.println("Imprimiendo: " + t);
        }
    }
}

