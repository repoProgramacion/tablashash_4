# hashing.weakhashmap

Tema: WeakHashMap. Claves debiles que pueden ser limpiadas por GC.

## Definicion

`WeakHashMap` mantiene claves con referencias debiles para permitir recoleccion de basura.

## Teoria breve

Si una clave no tiene referencias fuertes, el GC puede eliminar su entrada del mapa.

## Explicacion del ejercicio

Se crea una clave temporal, se elimina la referencia y se fuerza GC para observar la posible eliminacion.

## Usos comunes

- Caches donde las claves no deben impedir el GC.
- Metadatos temporales asociados a objetos.

## Ejecutar

```bash
mvn -q -Dexec.mainClass=edu.universidad.hashing.weakhashmap.Main exec:java
```
