package academica;

import java.time.LocalDate;
import java.util.*;

public class AgendaRepository {
    private TreeMap<LocalDate, List<Actividad>> agenda;

    public AgendaRepository() {
        this.agenda = new TreeMap<>();
    }

    public void agregarActividad(LocalDate fecha, Actividad actividad) {
        agenda.computeIfAbsent(fecha, f -> new ArrayList<>()).add(actividad);
    }

    public Map.Entry<LocalDate, List<Actividad>> obtenerProxima(LocalDate hoy) {
        return agenda.ceilingEntry(hoy); // primera fecha >= hoy
    }

    public SortedMap<LocalDate, List<Actividad>> obtenerRango(LocalDate desde, LocalDate hasta) {
        return agenda.subMap(desde, true, hasta, true);
    }

    public NavigableMap<LocalDate, List<Actividad>> obtenerTodas() {
        return new TreeMap<>(agenda); // copia defensiva
    }
}

