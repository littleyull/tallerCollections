package lote;

public class Main {
    public static void main(String[] args) {
        ProcesadorLotes procesador = new ProcesadorLotes();

        procesador.agregarLote(new Lote("Lote A"));
        procesador.agregarLote(new Lote("Lote B"));
        procesador.agregarLoteUrgente(new Lote("Lote Urgente 1"));
        procesador.agregarLote(new Lote("Lote C"));
        procesador.agregarLoteUrgente(new Lote("Lote Urgente 2"));

        procesador.procesar();
    }
}

