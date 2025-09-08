package navegacion;

import java.util.ArrayDeque;

public class HistorialNavegacion {
    private ArrayDeque<String> pilaAtras;
    private ArrayDeque<String> pilaAdelante;
    private String paginaActual;

    public HistorialNavegacion() {
        this.pilaAtras = new ArrayDeque<>();
        this.pilaAdelante = new ArrayDeque<>();
        this.paginaActual = null;
    }

    // Visitar una nueva página
    public void visitar(String url) {
        if (paginaActual != null) {
            pilaAtras.push(paginaActual);
        }
        paginaActual = url;
        pilaAdelante.clear(); // al visitar, se borra la pila adelante
    }

    // Ir atrás
    public void atras() {
        if (!pilaAtras.isEmpty()) {
            pilaAdelante.push(paginaActual);
            paginaActual = pilaAtras.pop();
        } else {
            System.out.println("No hay más páginas atrás.");
        }
    }

    // Ir adelante
    public void adelante() {
        if (!pilaAdelante.isEmpty()) {
            pilaAtras.push(paginaActual);
            paginaActual = pilaAdelante.pop();
        } else {
            System.out.println("No hay más páginas adelante.");
        }
    }

    public String getPaginaActual() {
        return paginaActual;
    }

    @Override
    public String toString() {
        return "Página actual: " + paginaActual +
                "\nAtrás: " + pilaAtras +
                "\nAdelante: " + pilaAdelante;
    }
}

