package laboratorio;

import java.util.Scanner;

public class AppLaboratorio {
    public static void main(String[] args) {
        ColaLaboratorio cola = new ColaLaboratorio();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- Gestión de Turnos de Laboratorio ---");
            System.out.println("1. Agregar estudiante normal");
            System.out.println("2. Agregar estudiante preferencial");
            System.out.println("3. Atender estudiante");
            System.out.println("4. Mostrar cola");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre del estudiante: ");
                    cola.agregarNormal(sc.nextLine());
                }
                case 2 -> {
                    System.out.print("Nombre del estudiante (preferencial): ");
                    cola.agregarPreferencial(sc.nextLine());
                }
                case 3 -> {
                    String atendido = cola.atender();
                    if (atendido != null) {
                        System.out.println("Atendiendo a: " + atendido);
                    } else {
                        System.out.println("No hay estudiantes en la cola.");
                    }
                }
                case 4 -> System.out.println("Cola actual: " + cola.verCola());
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
