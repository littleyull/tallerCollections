package navegacion;

public class Navegador {
    private HistorialNavegacion historial;

    public Navegador() {
        this.historial = new HistorialNavegacion();
    }

    public void visitarPagina(String url) {
        historial.visitar(url);
        mostrarEstado();
    }

    public void irAtras() {
        historial.atras();
        mostrarEstado();
    }

    public void irAdelante() {
        historial.adelante();
        mostrarEstado();
    }

    private void mostrarEstado() {
        System.out.println(historial);
        System.out.println("----------------------------");
    }
}
