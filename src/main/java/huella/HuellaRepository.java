package huella;

import java.util.HashSet;
import java.util.Set;

public class HuellaRepository {
    private Set<String> huellasRegistradas;

    public HuellaRepository() {
        this.huellasRegistradas = new HashSet<>();
    }

    public boolean registrarHuella(String id) {
        // HashSet.add() devuelve false si ya existe
        return huellasRegistradas.add(id);
    }

    public int totalHuellas() {
        return huellasRegistradas.size();
    }

    public Set<String> getHuellasRegistradas() {
        // devolvemos copia para no exponer la colección interna
        return new HashSet<>(huellasRegistradas);
    }
}

