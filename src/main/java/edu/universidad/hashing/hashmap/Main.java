package edu.universidad.hashing.hashmap;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Tema: HashMap.
 * Explica mapa hash no ordenado, admite null y ofrece acceso promedio O(1).
 */
public class Main {
    public static void main(String[] args) {
        Map<String, Integer> edades = new HashMap<>();

        // HashMap permite una clave null.
        edades.put(null, 99);
        edades.put("Ana", 20);
        edades.put("Luis", 22);
        edades.put("Ana", 21); // Sobrescribe la entrada anterior.

        System.out.println("Edad de Ana: " + edades.get("Ana"));
        System.out.println("Clave null: " + edades.get(null));
        System.out.println("Total entradas: " + edades.size());

        // Conteo de palabras usando computeIfAbsent y actualizacion manual.
        List<String> palabras = List.of("rojo", "azul", "rojo", "verde", "azul", "rojo");
        Map<String, Integer> conteo = new HashMap<>();
        for (String palabra : palabras) {
            conteo.computeIfAbsent(palabra, k -> 0);
            conteo.put(palabra, conteo.get(palabra) + 1);
        }
        System.out.println("Conteo: " + conteo);
    }
}
