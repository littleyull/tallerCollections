package conteo;

import java.util.*;

public class AccesoService {
    private AccesoRepository repository;

    public AccesoService(AccesoRepository repository) {
        this.repository = repository;
    }

    public void registrarAcceso(String usuario) {
        repository.registrarAcceso(usuario);
    }

    public void mostrarTop3() {
        Hashtable<String, Integer> datos = repository.obtenerTodos();

        // Convertimos a lista y ordenamos descendentemente por conteo
        List<Map.Entry<String, Integer>> lista = new ArrayList<>(datos.entrySet());
        lista.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        System.out.println("=== TOP 3 USUARIOS POR ACCESOS ===");
        for (int i = 0; i < Math.min(3, lista.size()); i++) {
            Map.Entry<String, Integer> e = lista.get(i);
            System.out.println((i + 1) + ". " + e.getKey() + " → " + e.getValue() + " accesos");
        }
    }
}

