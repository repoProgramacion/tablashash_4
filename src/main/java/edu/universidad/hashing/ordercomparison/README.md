# hashing.ordercomparison

Tema: comparacion de ordenes entre Map (HashMap, LinkedHashMap, TreeMap, ConcurrentHashMap).

## Definicion

La iteracion de claves depende de la implementacion del `Map`.

## Teoria breve

`HashMap` y `ConcurrentHashMap` no garantizan orden, `LinkedHashMap` conserva insercion y `TreeMap` ordena por clave.

## Explicacion del ejercicio

Se insertan las mismas claves en diferentes mapas para comparar el orden de salida.

## Ejecutar

```bash
mvn -q -Dexec.mainClass=edu.universidad.hashing.ordercomparison.Main exec:java
```

## Usos comunes

- Seleccionar el `Map` adecuado segun el orden requerido.
- Documentar comportamiento de iteracion en colecciones.
