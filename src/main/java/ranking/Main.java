package ranking;

public class Main {
    public static void main(String[] args) {
        RankingService service = new RankingService();

        // Insertar deportistas (con empates en puntaje)
        service.agregarDeportista(new Deportista("Ana", "Gómez", 90));
        service.agregarDeportista(new Deportista("Luis", "Martínez", 100));
        service.agregarDeportista(new Deportista("María", "Álvarez", 100));
        service.agregarDeportista(new Deportista("Pedro", "Santos", 85));
        service.agregarDeportista(new Deportista("Sofía", "Martínez", 90));
        service.agregarDeportista(new Deportista("Jorge", "Ramírez", 100));
        service.agregarDeportista(new Deportista("Elena", "Zapata", 95));

        // Mostrar top 10
        service.mostrarTop(10);
    }
}

