package laboratorio;

import java.util.LinkedList;

public class ColaLaboratorio {
    private LinkedList<String> cola = new LinkedList<>();

    public void agregarNormal(String estudiante) {
        cola.addLast(estudiante);
    }

    public void agregarPreferencial(String estudiante) {
        cola.addFirst(estudiante);
    }

    public String atender() {
        return cola.pollFirst();
    }

    public LinkedList<String> verCola() {
        return new LinkedList<>(cola); // devolver copia para proteger datos
    }

    public boolean estaVacia() {
        return cola.isEmpty();
    }
}

