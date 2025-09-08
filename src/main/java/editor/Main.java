package editor;

public class Main {
    public static void main(String[] args) {
        Editor editor = new Editor();

        // Aplicamos operaciones
        editor.aplicarOperacion(new Rotar());
        editor.aplicarOperacion(new Recortar());
        editor.aplicarOperacion(new AjustarBrillo());
        editor.aplicarOperacion(new Rotar());

        editor.mostrarEstado(); // estado con 4 operaciones

        // Deshacemos 3 veces
        editor.deshacer();
        editor.mostrarEstado();

        editor.deshacer();
        editor.mostrarEstado();

        editor.deshacer();
        editor.mostrarEstado();
    }
}

