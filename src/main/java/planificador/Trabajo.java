package planificador;

import java.time.LocalDateTime;

public class Trabajo {
    private String nombre;
    private int tamano; // en páginas
    private LocalDateTime timestamp;

    public Trabajo(String nombre, int tamano, LocalDateTime timestamp) {
        this.nombre = nombre;
        this.tamano = tamano;
        this.timestamp = timestamp;
    }

    public String getNombre() {
        return nombre;
    }

    public int getTamano() {
        return tamano;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return nombre + " (" + tamano + " págs, " + timestamp + ")";
    }
}

