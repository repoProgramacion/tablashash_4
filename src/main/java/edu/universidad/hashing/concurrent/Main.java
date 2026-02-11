package edu.universidad.hashing.concurrent;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Tema: ConcurrentHashMap.
 * Explica actualizaciones seguras desde multiples hilos.
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Map<String, Integer> conteo = new ConcurrentHashMap<>();
        List<String> palabras = Arrays.asList("rojo", "azul", "rojo", "verde", "azul", "rojo");

        ExecutorService pool = Executors.newFixedThreadPool(2);
        for (String palabra : palabras) {
            // merge evita condiciones de carrera al sumar.
            pool.execute(() -> conteo.merge(palabra, 1, Integer::sum));
        }

        pool.shutdown();
        pool.awaitTermination(2, TimeUnit.SECONDS);

        System.out.println("Conteo concurrente: " + conteo);
    }
}
