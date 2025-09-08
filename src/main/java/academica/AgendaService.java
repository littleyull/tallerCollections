package academica;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class AgendaService {
    private AgendaRepository repository;

    public AgendaService(AgendaRepository repository) {
        this.repository = repository;
    }

    public void registrarActividad(LocalDate fecha, String descripcion) {
        repository.agregarActividad(fecha, new Actividad(descripcion));
        System.out.println("Agregada actividad en " + fecha + ": " + descripcion);
    }

    public void mostrarProxima(LocalDate hoy) {
        Map.Entry<LocalDate, List<Actividad>> proxima = repository.obtenerProxima(hoy);
        if (proxima != null) {
            System.out.println("Próximas actividades en " + proxima.getKey() + ": " + proxima.getValue());
        } else {
            System.out.println("No hay actividades programadas a partir de " + hoy);
        }
    }

    public void generarReporte(LocalDate desde, LocalDate hasta) {
        System.out.println("===== REPORTE DE ACTIVIDADES =====");
        Map<LocalDate, List<Actividad>> rango = repository.obtenerRango(desde, hasta);
        if (rango.isEmpty()) {
            System.out.println("No hay actividades entre " + desde + " y " + hasta);
        } else {
            for (Map.Entry<LocalDate, List<Actividad>> entry : rango.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }
}

