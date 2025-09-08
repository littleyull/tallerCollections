package huella;

public class Main {
    public static void main(String[] args) {
        HuellaRepository repo = new HuellaRepository();
        ControlAcceso control = new ControlAcceso(repo);

        // Intentos de registro (algunos duplicados)
        control.intentarRegistro("HUELLA-001");
        control.intentarRegistro("HUELLA-002");
        control.intentarRegistro("HUELLA-001"); // duplicado
        control.intentarRegistro("HUELLA-003");
        control.intentarRegistro("HUELLA-002"); // duplicado

        // Resumen final
        control.mostrarResumen();
    }
}

