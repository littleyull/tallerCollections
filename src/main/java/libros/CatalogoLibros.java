package libros;

import java.util.*;

public class CatalogoLibros {
    private List<Libro> libros = new ArrayList<>();

    // Agregar libro
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    // Eliminar libro por ISBN
    public boolean eliminarPorIsbn(String isbn) {
        return libros.removeIf(libro -> libro.getIsbn().equals(isbn));
    }

    // Buscar por autor
    public List<Libro> buscarPorAutor(String autor) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro libro : libros) {
            if (libro.getAutor().equalsIgnoreCase(autor)) {
                resultado.add(libro);
            }
        }
        return resultado;
    }

    // Listar por año ascendente
    public List<Libro> listarPorAnioAsc() {
        List<Libro> copia = new ArrayList<>(libros);
        copia.sort(Comparator.comparingInt(Libro::getAnio));
        return copia;
    }

    // Obtener los 5 más recientes
    public List<Libro> obtener5MasRecientes() {
        List<Libro> copia = new ArrayList<>(libros);
        copia.sort(Comparator.comparingInt(Libro::getAnio).reversed());
        return copia.subList(0, Math.min(5, copia.size()));
    }
}
