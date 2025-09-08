package editor;

public class Imagen {
    private String estado;

    public Imagen() {
        this.estado = "Imagen inicial";
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return estado;
    }
}

