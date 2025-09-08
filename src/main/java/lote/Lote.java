package lote;

public class Lote {
    private String nombre;

    public Lote(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Lote: " + nombre;
    }
}

