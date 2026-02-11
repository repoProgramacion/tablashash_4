package edu.universidad.hashing.ordercomparison;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Tema: comparacion de ordenes.
 * Explica como diferentes Map muestran el orden de claves.
 */
public class Main {
    public static void main(String[] args) {
        Map<String, Integer> hashMap = new HashMap<>();
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        Map<String, Integer> treeMap = new TreeMap<>();
        Map<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();

        String[] claves = {"b", "a", "c", "d"};

        for (int i = 0; i < claves.length; i++) {
            String clave = claves[i];
            int valor = i + 1;
            hashMap.put(clave, valor);
            linkedHashMap.put(clave, valor);
            treeMap.put(clave, valor);
            concurrentHashMap.put(clave, valor);
        }

        System.out.println("HashMap (orden no garantizado): " + hashMap.keySet());
        System.out.println("LinkedHashMap (orden insercion): " + linkedHashMap.keySet());
        System.out.println("TreeMap (orden natural): " + treeMap.keySet());
        System.out.println("ConcurrentHashMap (orden no garantizado): " + concurrentHashMap.keySet());
    }
}
