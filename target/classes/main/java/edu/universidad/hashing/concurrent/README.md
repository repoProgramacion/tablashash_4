# hashing.concurrent

Tema: ConcurrentHashMap. Actualizaciones seguras desde multiples hilos.

## Definicion

`ConcurrentHashMap` es un `Map` concurrente optimizado para acceso paralelo.

## Teoria breve

Permite concurrencia sin bloquear toda la tabla, y ofrece operaciones atomicas como `merge`.

## Explicacion del ejercicio

Dos hilos actualizan un conteo de palabras usando `merge` para evitar condiciones de carrera.

## Ejecutar

```bash
mvn -q -Dexec.mainClass=edu.universidad.hashing.concurrent.Main exec:java
```

## Usos comunes

- Contadores y caches en aplicaciones multi-hilo.
- Tablas compartidas con alta concurrencia.
