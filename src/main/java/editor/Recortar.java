package editor;

public class Recortar implements Operacion {
    @Override
    public void ejecutar(Imagen img) {
        img.setEstado(img.getEstado() + " -> Recortada");
    }

    @Override
    public void deshacer(Imagen img) {
        img.setEstado(img.getEstado().replace(" -> Recortada", ""));
    }
}

