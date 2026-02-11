package edu.universidad.hashing.basics;

import java.util.Arrays;

/**
 * Tema: hashing basico.
 * Explica hashCode y una funcion hash simple con modulo para ubicar claves.
 */
public class Main {
    public static void main(String[] args) {
        String a = "hola";
        String b = "hola";
        String c = "hola!";

        System.out.println("hashCode a: " + a.hashCode());
        System.out.println("hashCode b: " + b.hashCode());
        System.out.println("hashCode c: " + c.hashCode());

        int[] claves = {10, 20, 17, 24, 31};
        int tamanoTabla = 7;
        int[] tabla = new int[tamanoTabla];
        Arrays.fill(tabla, -1);

        // Hash simple: clave % tamanoTabla para obtener el indice.
        for (int clave : claves) {
            int indice = hashSimple(clave, tamanoTabla);
            System.out.println("Clave " + clave + " -> indice " + indice);
            tabla[indice] = clave;
        }

        System.out.println("Tabla final: " + Arrays.toString(tabla));
    }

    private static int hashSimple(int clave, int tamanoTabla) {
        // Math.floorMod evita negativos si la clave es negativa.
        return Math.floorMod(clave, tamanoTabla);
    }
}
