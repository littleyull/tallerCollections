package cache;

public class Main {
    public static void main(String[] args) {
        CacheService<Integer, String> cache = new CacheService<>(3);

        // Insertar elementos
        cache.put(1, "A");
        cache.put(2, "B");
        cache.put(3, "C");
        cache.mostrarEstado();

        // Acceder a una clave para "promoverla"
        cache.get(1);
        cache.mostrarEstado();

        // Insertar nueva clave -> se elimina la menos usada (2)
        cache.put(4, "D");
        cache.mostrarEstado();

        // Acceder clave 3 y agregar otra
        cache.get(3);
        cache.put(5, "E");
        cache.mostrarEstado();
    }
}
