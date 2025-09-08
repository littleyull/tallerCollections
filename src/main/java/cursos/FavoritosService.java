package cursos;

public class FavoritosService {
    private FavoritosRepository repository;

    public FavoritosService(FavoritosRepository repository) {
        this.repository = repository;
    }

    public void marcarFavorito(Curso curso) {
        if (repository.agregar(curso)) {
            System.out.println("Curso agregado a favoritos: " + curso);
        } else {
            System.out.println("El curso ya estaba en favoritos: " + curso);
        }
    }

    public void eliminarFavorito(Curso curso) {
        if (repository.eliminar(curso)) {
            System.out.println("Curso eliminado de favoritos: " + curso);
        } else {
            System.out.println("El curso no estaba en favoritos: " + curso);
        }
    }

    public void mostrarFavoritos() {
        System.out.println("Favoritos en orden de marcación: " + repository.obtenerTodos());
    }
}

