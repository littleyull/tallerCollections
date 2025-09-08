package depuracion;

public class Main {
    public static void main(String[] args) {
        CorreoRepository repo = new CorreoRepository();
        CorreoService service = new CorreoService(repo);

        // Agregar correos
        repo.agregarCorreo("ana@gmail.com");
        repo.agregarCorreo("luis@yahoo.com");
        repo.agregarCorreo("maria@empresa.com");
        repo.agregarCorreo("pedro@gmail.com");
        repo.agregarCorreo("sofia@outlook.com");

        service.mostrarCorreos();

        // Depurar eliminando dominios vetados
        service.depurarCorreos("gmail.com", "yahoo.com");

        service.mostrarCorreos();
    }
}

