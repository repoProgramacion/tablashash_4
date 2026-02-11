# hashing.caffeine

Tema: Caffeine. Cache con eviction por tamano y expiracion.

## Definicion

Caffeine es una libreria de cache en memoria de alto rendimiento para Java.

## Teoria breve

Permite politicas de eviction por tamano y expiracion por tiempo, con cargas bajo demanda.

## Explicacion del ejercicio

Se crea una cache pequena con expiracion, se consulta un valor con loader y se observa su vencimiento.

## Ejecutar

```bash
mvn -q -Dexec.mainClass=edu.universidad.hashing.caffeine.Main exec:java
```

## Usos comunes

- Caches locales de lectura rapida.
- Memoizacion de consultas a BD o API.
