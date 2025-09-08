package lote;

import java.util.ArrayDeque;

public class ProcesadorLotes {
    private ArrayDeque<Lote> cola;

    public ProcesadorLotes() {
        this.cola = new ArrayDeque<>();
    }

    // Añadir al final (normal)
    public void agregarLote(Lote lote) {
        cola.addLast(lote);
        System.out.println("Agregado al final: " + lote);
    }

    // Añadir al inicio (urgente)
    public void agregarLoteUrgente(Lote lote) {
        cola.addFirst(lote);
        System.out.println("Agregado al inicio (URGENTE): " + lote);
    }

    // Procesar en orden real de ejecución
    public void procesar() {
        System.out.println("=== INICIANDO PROCESAMIENTO ===");
        while (!cola.isEmpty()) {
            Lote lote = cola.pollFirst();
            System.out.println("Procesando " + lote);
        }
    }
}

