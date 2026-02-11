package edu.universidad.hashing.hashtable;

import java.util.Hashtable;

/**
 * Tema: Hashtable.
 * Explica mapa sincronizado (legado) que no permite null.
 */
public class Main {
    public static void main(String[] args) {
        Hashtable<String, Integer> tabla = new Hashtable<>();
        tabla.put("uno", 1);
        tabla.put("dos", 2);

        System.out.println("Hashtable: " + tabla);

        try {
            tabla.put(null, 3); // Hashtable no permite null.
        } catch (NullPointerException ex) {
            System.out.println("Error esperado al usar null: " + ex.getClass().getSimpleName());
        }
    }
}
