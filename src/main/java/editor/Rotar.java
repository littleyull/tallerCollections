package editor;

public class Rotar implements Operacion {
    @Override
    public void ejecutar(Imagen img) {
        img.setEstado(img.getEstado() + " -> Rotada");
    }

    @Override
    public void deshacer(Imagen img) {
        img.setEstado(img.getEstado().replace(" -> Rotada", ""));
    }
}

