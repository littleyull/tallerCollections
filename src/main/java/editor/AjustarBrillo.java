package editor;

public class AjustarBrillo implements Operacion {
    @Override
    public void ejecutar(Imagen img) {
        img.setEstado(img.getEstado() + " -> Brillo ajustado");
    }

    @Override
    public void deshacer(Imagen img) {
        img.setEstado(img.getEstado().replace(" -> Brillo ajustado", ""));
    }
}

