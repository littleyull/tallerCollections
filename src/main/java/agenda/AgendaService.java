package agenda;

import java.time.LocalDateTime;
import java.util.NavigableSet;

public class AgendaService {
    private AgendaRepository repository;

    public AgendaService(AgendaRepository repository) {
        this.repository = repository;
    }

    public void programarReunion(Reunion reunion) {
        if (repository.agregar(reunion)) {
            System.out.println("Reunión programada: " + reunion);
        } else {
            System.out.println("Ya existe una reunión en esa fecha-hora: " + reunion);
        }
    }

    public void mostrarAgenda() {
        System.out.println("Agenda completa en orden cronológico:");
        for (Reunion r : repository.obtenerTodas()) {
            System.out.println(" - " + r);
        }
    }

    public void mostrarPrimeraUltima() {
        System.out.println("Primera reunión: " + repository.obtenerPrimera());
        System.out.println("Última reunión: " + repository.obtenerUltima());
    }

    public void mostrarRango(LocalDateTime desde, LocalDateTime hasta) {
        NavigableSet<Reunion> rango = repository.obtenerSubRango(desde, hasta);
        System.out.println("Reuniones desde " + desde + " hasta " + hasta + ":");
        for (Reunion r : rango) {
            System.out.println(" - " + r);
        }
    }
}

