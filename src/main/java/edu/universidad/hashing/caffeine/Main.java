package edu.universidad.hashing.caffeine;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

import java.time.Duration;

/**
 * Tema: Caffeine (cache).
 * Explica eviction por tamano y expiracion por tiempo.
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Cache<String, String> cache = Caffeine.newBuilder()
                .maximumSize(2)
                .expireAfterWrite(Duration.ofSeconds(1))
                .build();

        // get con loader: calcula el valor si no existe.
        String valor = cache.get("a", k -> "dato-" + k);
        System.out.println("Primer get: " + valor);

        System.out.println("Segundo get: " + cache.getIfPresent("a"));

        Thread.sleep(1100);
        System.out.println("Despues de expirar: " + cache.getIfPresent("a"));
    }
}
