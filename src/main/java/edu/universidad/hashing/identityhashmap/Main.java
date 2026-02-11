package edu.universidad.hashing.identityhashmap;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

/**
 * Tema: IdentityHashMap.
 * Explica que compara claves por referencia (==) y no por equals.
 */
public class Main {
    public static void main(String[] args) {
        String a1 = new String("hola");
        String a2 = new String("hola");

        Map<String, Integer> normal = new HashMap<>();
        normal.put(a1, 1);
        normal.put(a2, 2); // Se considera la misma clave por equals.

        Map<String, Integer> identidad = new IdentityHashMap<>();
        identidad.put(a1, 1);
        identidad.put(a2, 2); // Se consideran claves distintas por referencia.

        System.out.println("HashMap size: " + normal.size());
        System.out.println("IdentityHashMap size: " + identidad.size());
    }
}
