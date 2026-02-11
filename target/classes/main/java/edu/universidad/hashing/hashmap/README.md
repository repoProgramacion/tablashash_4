# hashing.hashmap

Tema: HashMap. Mapa hash no ordenado con acceso promedio O(1) y soporte de null.

## Definicion

`HashMap` es una implementacion de `Map` basada en hashing para acceso rapido por clave.

## Teoria breve

Ofrece operaciones promedio O(1) para insertar y buscar, no mantiene orden y permite `null` en clave y valor.

## Explicacion del ejercicio

Se insertan claves (incluyendo `null`), se observa el reemplazo por clave repetida y se hace un conteo de palabras.

## Usos comunes

- Conteo de frecuencias, caches sencillas y diccionarios.
- Acceso rapido por clave en estructuras de datos.

## Ejecutar

```bash
mvn -q -Dexec.mainClass=edu.universidad.hashing.hashmap.Main exec:java
```
