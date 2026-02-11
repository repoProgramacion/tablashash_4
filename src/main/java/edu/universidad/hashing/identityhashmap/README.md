# hashing.identityhashmap

Tema: IdentityHashMap. Compara claves por referencia (==) y no por equals.

## Definicion

`IdentityHashMap` usa igualdad por referencia para claves, no por `equals`.

## Teoria breve

Dos objetos distintos pero equivalentes por `equals` se consideran claves diferentes.

## Explicacion del ejercicio

Se insertan dos `String` con el mismo contenido para comparar el tamano del mapa normal vs identidad.

## Ejecutar

```bash
mvn -q -Dexec.mainClass=edu.universidad.hashing.identityhashmap.Main exec:java
```

## Usos comunes

- Mapas donde importa la identidad del objeto.
- Casos avanzados de serializacion o metadatos por instancia.
