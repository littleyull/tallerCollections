package invertido;

public class Main {
    public static void main(String[] args) {
        IndiceInvertido indice = new IndiceInvertido();

        indice.agregar("java", 12);
        indice.agregar("patrones", 45);
        indice.agregar("java", 30);
        indice.agregar("solid", 18);
        indice.agregar("java", 12); // duplicado, no se repite
        indice.agregar("patrones", 5);

        indice.mostrarIndice();

        System.out.println("\nConsulta de páginas para \"java\": " + indice.consultar("java"));
        System.out.println("Consulta de páginas para \"solid\": " + indice.consultar("solid"));
        System.out.println("Consulta de páginas para \"python\": " + indice.consultar("python"));
    }
}
