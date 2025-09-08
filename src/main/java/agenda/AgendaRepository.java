package agenda;

import java.time.LocalDateTime;
import java.util.NavigableSet;
import java.util.TreeSet;

public class AgendaRepository {
    private TreeSet<Reunion> reuniones;

    public AgendaRepository() {
        this.reuniones = new TreeSet<>();
    }

    public boolean agregar(Reunion reunion) {
        return reuniones.add(reunion); // false si ya existe
    }

    public Reunion obtenerPrimera() {
        return reuniones.first();
    }

    public Reunion obtenerUltima() {
        return reuniones.last();
    }

    public NavigableSet<Reunion> obtenerSubRango(LocalDateTime desde, LocalDateTime hasta) {
        return reuniones.subSet(
                new Reunion(desde, ""),
                true,
                new Reunion(hasta, ""),
                true
        );
    }

    public NavigableSet<Reunion> obtenerTodas() {
        return new TreeSet<>(reuniones); // copia defensiva
    }
}

