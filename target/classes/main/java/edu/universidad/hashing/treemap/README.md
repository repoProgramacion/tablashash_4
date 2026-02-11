# hashing.treemap

Tema: TreeMap. Mapa ordenado por clave con operaciones logaritmicas.

## Definicion

`TreeMap` es un `Map` ordenado por clave basado en arboles balanceados.

## Teoria breve

Las operaciones de busqueda e insercion son O(log n), y permite vistas por rango.

## Explicacion del ejercicio

Se insertan claves fuera de orden y se muestra el orden natural, junto con consultas `floor`, `ceiling` y un subrango.

## Ejecutar

```bash
mvn -q -Dexec.mainClass=edu.universidad.hashing.treemap.Main exec:java
```

## Usos comunes

- Rangos y consultas ordenadas por clave.
- Reportes ordenados y navegacion por claves.
