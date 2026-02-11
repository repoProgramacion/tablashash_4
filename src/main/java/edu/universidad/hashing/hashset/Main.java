package edu.universidad.hashing.hashset;

import java.util.HashSet;
import java.util.Set;

/**
 * Tema: HashSet.
 * Explica un conjunto basado en hash: no permite duplicados y no ordena.
 */
public class Main {
    public static void main(String[] args) {
        Set<String> colores = new HashSet<>();
        colores.add("rojo");
        colores.add("azul");
        colores.add("verde");
        colores.add("azul"); // Duplicado, no se agrega.

        System.out.println("Colores: " + colores);
        System.out.println("Contiene rojo: " + colores.contains("rojo"));

        colores.remove("verde");
        System.out.println("Despues de borrar: " + colores);
    }
}
