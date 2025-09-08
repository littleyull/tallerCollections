package cache;

public class CacheService<K, V> {
    private LRUCache<K, V> cache;

    public CacheService(int capacidad) {
        this.cache = new LRUCache<>(capacidad);
    }

    public void put(K key, V value) {
        cache.put(key, value);
        System.out.println("Insertado: " + key + " → " + value);
    }

    public V get(K key) {
        V value = cache.get(key);
        if (value != null) {
            System.out.println("Accedido: " + key + " → " + value);
        } else {
            System.out.println("Clave no encontrada: " + key);
        }
        return value;
    }

    public void mostrarEstado() {
        System.out.println("Estado actual de la caché: " + cache);
    }
}

