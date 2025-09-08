package conteo;

import java.util.Hashtable;

public class AccesoRepository {
    private Hashtable<String, Integer> accesos;

    public AccesoRepository() {
        this.accesos = new Hashtable<>();
    }

    public synchronized void registrarAcceso(String usuario) {
        accesos.put(usuario, accesos.getOrDefault(usuario, 0) + 1);
    }

    public Hashtable<String, Integer> obtenerTodos() {
        return new Hashtable<>(accesos); // copia defensiva
    }
}

