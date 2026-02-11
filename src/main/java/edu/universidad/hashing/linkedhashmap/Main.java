package edu.universidad.hashing.linkedhashmap;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Tema: LinkedHashMap.
 * Explica orden de insercion y orden por acceso para LRU.
 */
public class Main {
    public static void main(String[] args) {
        Map<String, Integer> insercion = new LinkedHashMap<>();
        insercion.put("uno", 1);
        insercion.put("dos", 2);
        insercion.put("tres", 3);

        System.out.println("Orden de insercion: " + insercion.keySet());

        // Orden por acceso para simular LRU.
        Map<String, Integer> lru = new LinkedHashMap<>(16, 0.75f, true);
        lru.put("A", 1);
        lru.put("B", 2);
        lru.put("C", 3);
        lru.get("A");
        lru.get("B");

        System.out.println("Orden LRU: " + lru.keySet());

        Map<String, Integer> cache = new LruCache(2);
        cache.put("X", 1);
        cache.put("Y", 2);
        cache.put("Z", 3); // Expulsa el mas antiguo.

        System.out.println("LRU con limite: " + cache.keySet());
    }

    // LRU sencillo usando removeEldestEntry.
    private static class LruCache extends LinkedHashMap<String, Integer> {
        private final int max;

        LruCache(int max) {
            super(16, 0.75f, true);
            this.max = max;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<String, Integer> eldest) {
            return size() > max;
        }
    }
}
