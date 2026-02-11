# hashing.linkedhashmap

Tema: LinkedHashMap. Mantiene orden de insercion o de acceso para LRU.

## Definicion

`LinkedHashMap` es un `HashMap` con una lista enlazada que conserva el orden.

## Teoria breve

Puede preservar el orden de insercion o el orden de acceso (util para caches LRU) con costo de memoria extra.

## Explicacion del ejercicio

Se muestra el orden de insercion, el orden por accesos recientes y un LRU con limite de capacidad.

## Ejecutar

```bash
mvn -q -Dexec.mainClass=edu.universidad.hashing.linkedhashmap.Main exec:java
```

## Usos comunes

- Caches LRU o con orden de insercion estable.
- Iteraciones con orden predecible.
