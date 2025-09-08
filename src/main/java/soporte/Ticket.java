package soporte;

import java.time.LocalDateTime;

public class Ticket implements Comparable<Ticket> {
    private String descripcion;
    private Severidad severidad;
    private LocalDateTime fechaCreacion;

    public Ticket(String descripcion, Severidad severidad, LocalDateTime fechaCreacion) {
        this.descripcion = descripcion;
        this.severidad = severidad;
        this.fechaCreacion = fechaCreacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Severidad getSeveridad() {
        return severidad;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    @Override
    public int compareTo(Ticket otro) {
        // 1. Comparar por severidad (descendente: mayor primero)
        int cmp = Integer.compare(otro.severidad.getNivel(), this.severidad.getNivel());
        if (cmp != 0) return cmp;

        // 2. Si empatan, comparar por fecha (más antigua primero)
        return this.fechaCreacion.compareTo(otro.fechaCreacion);
    }

    @Override
    public String toString() {
        return "[" + severidad + "] " + descripcion + " (" + fechaCreacion + ")";
    }
}

