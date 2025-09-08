package cursos;

import java.util.LinkedHashSet;
import java.util.Set;

public class FavoritosRepository {
    private Set<Curso> favoritos;

    public FavoritosRepository() {
        this.favoritos = new LinkedHashSet<>();
    }

    public boolean agregar(Curso curso) {
        return favoritos.add(curso); // false si ya existe
    }

    public boolean eliminar(Curso curso) {
        return favoritos.remove(curso);
    }

    public Set<Curso> obtenerTodos() {
        return new LinkedHashSet<>(favoritos); // devolver copia
    }
}

