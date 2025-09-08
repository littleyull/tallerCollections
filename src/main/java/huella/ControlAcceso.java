package huella;

public class ControlAcceso {
    private HuellaRepository repository;

    public ControlAcceso(HuellaRepository repository) {
        this.repository = repository;
    }

    public void intentarRegistro(String id) {
        boolean registrado = repository.registrarHuella(id);
        if (registrado) {
            System.out.println("Huella registrada con éxito: " + id);
        } else {
            System.out.println("ERROR: La huella con ID " + id + " ya existe. Registro rechazado.");
        }
    }

    public void mostrarResumen() {
        System.out.println("Total de huellas registradas: " + repository.totalHuellas());
        System.out.println("IDs: " + repository.getHuellasRegistradas());
    }
}

