package agenda;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        AgendaRepository repo = new AgendaRepository();
        AgendaService service = new AgendaService(repo);

        // Crear reuniones
        service.programarReunion(new Reunion(LocalDateTime.of(2025, 9, 10, 9, 0), "Revisión de proyecto"));
        service.programarReunion(new Reunion(LocalDateTime.of(2025, 9, 7, 14, 0), "Planificación mensual"));
        service.programarReunion(new Reunion(LocalDateTime.of(2025, 9, 25, 16, 30), "Entrega de resultados"));
        service.programarReunion(new Reunion(LocalDateTime.of(2025, 9, 7, 14, 0), "Duplicada")); // no se agrega

        // Mostrar agenda completa
        service.mostrarAgenda();

        // Primera y última
        service.mostrarPrimeraUltima();

        // Subrango: hoy al fin de mes
        LocalDate hoy = LocalDate.of(2025, 9, 7);
        LocalDateTime desde = LocalDateTime.of(hoy, LocalTime.MIN);
        LocalDateTime hasta = LocalDateTime.of(hoy.withDayOfMonth(hoy.lengthOfMonth()), LocalTime.MAX);

        service.mostrarRango(desde, hasta);
    }
}

