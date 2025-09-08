package invertido;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class IndiceInvertido {
    private Map<String, TreeSet<Integer>> indice;

    public IndiceInvertido() {
        this.indice = new HashMap<>();
    }

    // Agregar una ocurrencia de palabra en una página
    public void agregar(String palabra, int pagina) {
        indice.putIfAbsent(palabra, new TreeSet<>());
        indice.get(palabra).add(pagina);
        System.out.println("Agregada palabra \"" + palabra + "\" en página " + pagina);
    }

    // Consultar páginas donde aparece una palabra
    public TreeSet<Integer> consultar(String palabra) {
        return indice.getOrDefault(palabra, new TreeSet<>());
    }

    // Mostrar todo el índice
    public void mostrarIndice() {
        System.out.println("=== Índice Invertido ===");
        for (Map.Entry<String, TreeSet<Integer>> entry : indice.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
