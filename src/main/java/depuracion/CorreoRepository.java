package depuracion;

import java.util.HashSet;
import java.util.Set;

public class CorreoRepository {
    private Set<String> correos;

    public CorreoRepository() {
        this.correos = new HashSet<>();
    }

    public void agregarCorreo(String correo) {
        correos.add(correo);
    }

    public Set<String> obtenerTodos() {
        return new HashSet<>(correos); // copia defensiva
    }

    public Set<String> getReferenciaInterna() {
        // Se expone intencionalmente para manipular con Iterator
        return correos;
    }

    public int totalCorreos() {
        return correos.size();
    }
}
