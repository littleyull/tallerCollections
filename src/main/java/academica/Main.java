package academica;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        AgendaRepository repo = new AgendaRepository();
        AgendaService service = new AgendaService(repo);

        // Registrar actividades
        service.registrarActividad(LocalDate.of(2025, 9, 10), "Examen de Matemáticas");
        service.registrarActividad(LocalDate.of(2025, 9, 7), "Entrega de proyecto");
        service.registrarActividad(LocalDate.of(2025, 9, 25), "Conferencia de Ingeniería");
        service.registrarActividad(LocalDate.of(2025, 9, 7), "Clase extra de Física");

        // Mostrar próxima actividad a partir de hoy
        LocalDate hoy = LocalDate.of(2025, 9, 7);
        service.mostrarProxima(hoy);

        // Generar reporte del 7 al 20 de septiembre
        service.generarReporte(
                LocalDate.of(2025, 9, 7),
                LocalDate.of(2025, 9, 20)
        );
    }
}
