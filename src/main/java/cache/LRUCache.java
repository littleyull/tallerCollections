package cache;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K, V> extends LinkedHashMap<K, V> {
    private final int capacidad;

    public LRUCache(int capacidad) {
        // true = mantener orden de acceso, no de inserción
        super(capacidad, 0.75f, true);
        this.capacidad = capacidad;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        // Se elimina automáticamente cuando excede la capacidad
        return size() > capacidad;
    }
}

