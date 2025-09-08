package reproduccion;

import java.util.LinkedList;

public class ListaReproduccion {
    private LinkedList<Cancion> canciones;
    private int cursor; // índice actual

    public ListaReproduccion() {
        this.canciones = new LinkedList<>();
        this.cursor = -1; // sin canción actual al inicio
    }

    public void agregarCancion(Cancion c) {
        canciones.add(c);
        if (cursor == -1) cursor = 0; // primera canción agregada
        System.out.println("Agregada: " + c);
    }

    public void moverCancion(int origen, int destino) {
        if (origen < 0 || origen >= canciones.size() ||
                destino < 0 || destino >= canciones.size()) {
            System.out.println("Índices inválidos.");
            return;
        }
        Cancion c = canciones.remove(origen);
        canciones.add(destino, c);
        System.out.println("Movida: " + c + " de " + origen + " a " + destino);
        if (cursor == origen) {
            cursor = destino;
        } else if (origen < cursor && destino >= cursor) {
            cursor--; // ajusta cursor si elementos se movieron delante
        } else if (origen > cursor && destino <= cursor) {
            cursor++; // ajusta cursor si elementos se movieron detrás
        }
    }

    public Cancion siguiente() {
        if (cursor + 1 < canciones.size()) {
            cursor++;
            return canciones.get(cursor);
        }
        System.out.println("Ya estás en la última canción.");
        return null;
    }

    public Cancion anterior() {
        if (cursor - 1 >= 0) {
            cursor--;
            return canciones.get(cursor);
        }
        System.out.println("Ya estás en la primera canción.");
        return null;
    }

    public Cancion actual() {
        if (cursor >= 0 && cursor < canciones.size()) {
            return canciones.get(cursor);
        }
        return null;
    }

    public void mostrarLista() {
        System.out.println("=== Lista de Reproducción ===");
        for (int i = 0; i < canciones.size(); i++) {
            String marca = (i == cursor) ? " <-- reproduciendo" : "";
            System.out.println(i + ". " + canciones.get(i) + marca);
        }
    }
}

