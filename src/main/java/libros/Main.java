package libros;

public class Main {
    public static void main(String[] args) {
        CatalogoLibros catalogo = new CatalogoLibros();

        // Agregar libros
        catalogo.agregarLibro(new Libro("El Quijote", "Cervantes", 1605, "111"));
        catalogo.agregarLibro(new Libro("Cien años de soledad", "García Márquez", 1967, "222"));
        catalogo.agregarLibro(new Libro("Rayuela", "Cortázar", 1963, "333"));
        catalogo.agregarLibro(new Libro("1984", "Orwell", 1949, "444"));
        catalogo.agregarLibro(new Libro("El amor en los tiempos del cólera", "García Márquez", 1985, "555"));
        catalogo.agregarLibro(new Libro("Ficciones", "Borges", 1944, "666"));

        // Buscar por autor
        System.out.println("Libros de García Márquez:");
        catalogo.buscarPorAutor("García Márquez").forEach(System.out::println);

        // Listar por año ascendente
        System.out.println("\nLibros por año ascendente:");
        catalogo.listarPorAnioAsc().forEach(System.out::println);

        // Top 5 más recientes
        System.out.println("\nLos 5 más recientes:");
        catalogo.obtener5MasRecientes().forEach(System.out::println);

        // Eliminar por ISBN
        catalogo.eliminarPorIsbn("444");
        System.out.println("\nDespués de eliminar ISBN 444:");
        catalogo.listarPorAnioAsc().forEach(System.out::println);
    }
}

