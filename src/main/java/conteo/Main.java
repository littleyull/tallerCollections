package conteo;

public class Main {
    public static void main(String[] args) {
        AccesoRepository repo = new AccesoRepository();
        AccesoService service = new AccesoService(repo);

        // Simular accesos
        service.registrarAcceso("Ana");
        service.registrarAcceso("Luis");
        service.registrarAcceso("Ana");
        service.registrarAcceso("Maria");
        service.registrarAcceso("Luis");
        service.registrarAcceso("Ana");
        service.registrarAcceso("Pedro");
        service.registrarAcceso("Maria");

        // Mostrar Top 3
        service.mostrarTop3();
    }
}

