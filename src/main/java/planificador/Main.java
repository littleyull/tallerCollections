package planificador;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        PlanificadorImpresion planificador = new PlanificadorImpresion();

        // Insertar trabajos (simulando antigüedad con pausas)
        planificador.agregarTrabajo("Documento A", 10);
        Thread.sleep(50);
        planificador.agregarTrabajo("Documento B", 5);
        Thread.sleep(50);
        planificador.agregarTrabajo("Documento C", 5);
        Thread.sleep(50);
        planificador.agregarTrabajo("Documento D", 20);

        // Procesar en orden óptimo
        planificador.procesarTrabajos();
    }
}

