# hashing.hashset

Tema: HashSet. Conjunto basado en hash sin duplicados ni orden garantizado.

## Definicion

`HashSet` es un conjunto basado en hashing que almacena elementos unicos.

## Teoria breve

No garantiza orden y sus operaciones promedio son O(1). Internamente usa un `HashMap` para gestionar la unicidad.

## Explicacion del ejercicio

Se agregan valores con un duplicado, se verifica pertenencia y se elimina un elemento.

## Usos comunes

- Eliminacion de duplicados.
- Pruebas de pertenencia rapidas.

## Ejecutar

```bash
mvn -q -Dexec.mainClass=edu.universidad.hashing.hashset.Main exec:java
```
