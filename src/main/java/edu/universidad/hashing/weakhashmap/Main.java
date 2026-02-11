package edu.universidad.hashing.weakhashmap;

import java.util.Map;
import java.util.WeakHashMap;

/**
 * Tema: WeakHashMap.
 * Explica que las claves son debiles y se eliminan tras GC.
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Map<String, String> mapa = new WeakHashMap<>();

        String clave = new String("temporal");
        mapa.put(clave, "valor");
        System.out.println("Antes GC: " + mapa);

        // Se elimina la referencia fuerte.
        clave = null;
        System.gc();
        Thread.sleep(50);

        System.out.println("Despues GC (no determinista): " + mapa);
    }
}
