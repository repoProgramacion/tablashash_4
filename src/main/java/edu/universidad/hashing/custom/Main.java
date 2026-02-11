package edu.universidad.hashing.custom;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Tema: claves personalizadas.
 * Explica la importancia de hashCode y equals consistentes.
 */
public class Main {
    public static void main(String[] args) {
        Map<Producto, Integer> stock = new HashMap<>();
        stock.put(new Producto(1, "Lapiz"), 100);
        stock.put(new Producto(2, "Cuaderno"), 50);
        stock.put(new Producto(1, "Lapiz"), 90); // Misma clave logica, reemplaza.

        System.out.println("Stock: " + stock);

        // Claves con hash malo: siguen funcionando, pero colisionan.
        Map<MalaClave, String> mapa = new HashMap<>();
        mapa.put(new MalaClave("A"), "uno");
        mapa.put(new MalaClave("B"), "dos");
        mapa.put(new MalaClave("C"), "tres");

        System.out.println("Mapa con colisiones: " + mapa);
    }

    // Clave con hashCode/equals bien definidos.
    private static final class Producto {
        private final int id;
        private final String nombre;

        Producto(int id, String nombre) {
            this.id = id;
            this.nombre = nombre;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Producto producto = (Producto) o;
            return id == producto.id && Objects.equals(nombre, producto.nombre);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, nombre);
        }

        @Override
        public String toString() {
            return "Producto{" + id + ", " + nombre + "}";
        }
    }

    // Clave con hashCode constante para forzar colisiones.
    private static final class MalaClave {
        private final String valor;

        MalaClave(String valor) {
            this.valor = valor;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            MalaClave malaClave = (MalaClave) o;
            return Objects.equals(valor, malaClave.valor);
        }

        @Override
        public int hashCode() {
            return 1; // Todas las claves colisionan.
        }

        @Override
        public String toString() {
            return valor;
        }
    }
}
