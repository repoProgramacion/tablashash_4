package edu.universidad.hashing.treemap;

import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/**
 * Tema: TreeMap.
 * Explica mapa ordenado por clave con operaciones logaritmicas.
 */
public class Main {
    public static void main(String[] args) {
        NavigableMap<Integer, String> mapa = new TreeMap<>();
        mapa.put(30, "treinta");
        mapa.put(10, "diez");
        mapa.put(20, "veinte");

        System.out.println("Ordenado: " + mapa);
        System.out.println("Floor(25): " + mapa.floorEntry(25));
        System.out.println("Ceiling(25): " + mapa.ceilingEntry(25));

        // Submapa por rango de claves.
        Map<Integer, String> rango = mapa.subMap(10, true, 20, true);
        System.out.println("Rango [10,20]: " + rango);
    }
}
