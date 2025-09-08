package editor;

import java.util.Stack;

public class Editor {
    private Imagen imagen;
    private Stack<Operacion> historial;

    public Editor() {
        this.imagen = new Imagen();
        this.historial = new Stack<>();
    }

    public void aplicarOperacion(Operacion op) {
        op.ejecutar(imagen);
        historial.push(op);
    }

    public void deshacer() {
        if (!historial.isEmpty()) {
            Operacion ultima = historial.pop();
            ultima.deshacer(imagen);
        } else {
            System.out.println("No hay operaciones para deshacer.");
        }
    }

    public void mostrarEstado() {
        System.out.println("Estado actual: " + imagen);
    }
}

