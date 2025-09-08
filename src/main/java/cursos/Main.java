package cursos;

public class Main {
    public static void main(String[] args) {
        FavoritosRepository repo = new FavoritosRepository();
        FavoritosService service = new FavoritosService(repo);

        Curso java = new Curso("C1", "Java Básico");
        Curso python = new Curso("C2", "Python Intermedio");
        Curso js = new Curso("C3", "JavaScript Avanzado");
        Curso javaAvanzado = new Curso("C4", "Java Avanzado");

        // Agregar favoritos
        service.marcarFavorito(java);
        service.marcarFavorito(python);
        service.marcarFavorito(js);

        service.mostrarFavoritos();

        // Intentar duplicado
        service.marcarFavorito(java);

        // Eliminar uno y volver a agregar
        service.eliminarFavorito(python);
        service.marcarFavorito(javaAvanzado);

        service.mostrarFavoritos();
    }
}

