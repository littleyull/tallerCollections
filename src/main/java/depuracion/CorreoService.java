package depuracion;

import java.util.Iterator;
import java.util.Set;

public class CorreoService {
    private CorreoRepository repository;

    public CorreoService(CorreoRepository repository) {
        this.repository = repository;
    }

    public void depurarCorreos(String... dominiosVetados) {
        Set<String> correos = repository.getReferenciaInterna();
        System.out.println("Tamaño inicial: " + correos.size());

        Iterator<String> it = correos.iterator();
        while (it.hasNext()) {
            String correo = it.next();
            for (String dominio : dominiosVetados) {
                if (correo.endsWith("@" + dominio)) {
                    System.out.println("Eliminando: " + correo);
                    it.remove(); // eliminación segura
                    break;
                }
            }
        }

        System.out.println("Tamaño final: " + correos.size());
    }

    public void mostrarCorreos() {
        System.out.println("Correos actuales: " + repository.obtenerTodos());
    }
}

