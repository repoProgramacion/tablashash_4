# Tablas Hash en Java (JDK 25)

Proyecto educativo con ejemplos cortos y comentados de hashing y mapas en Java. Cada paquete tiene su propio `Main` para ejecutar el ejemplo.

## Paquetes incluidos

- `edu.universidad.hashing.basics` — hashCode y hash simple con modulo
- `edu.universidad.hashing.hashset` — `HashSet` (duplicados y busqueda)
- `edu.universidad.hashing.hashmap` — `HashMap` (nulos, colisiones lógicas, conteo con `computeIfAbsent`)
- `edu.universidad.hashing.linkedhashmap` — `LinkedHashMap` (orden de insercion y LRU)
- `edu.universidad.hashing.hashtable` — `Hashtable` (sin nulos, sincronizado)
- `edu.universidad.hashing.concurrent` — `ConcurrentHashMap` (actualizacion segura en paralelo)
- `edu.universidad.hashing.identityhashmap` — `IdentityHashMap` (comparacion por referencia)
- `edu.universidad.hashing.weakhashmap` — `WeakHashMap` (claves debiles)
- `edu.universidad.hashing.treemap` — `TreeMap` (ordenado, rangos)
- `edu.universidad.hashing.custom` — claves con `hashCode` y `equals` bien definidos
- `edu.universidad.hashing.caffeine` — cache con Caffeine (expiracion y maximo)
- `edu.universidad.hashing.ordercomparison` — comparacion de ordenes entre mapas

## Requisitos

- JDK 25
- Maven 3.9+ (recomendado)

## Ejecutar un ejemplo

Ejemplos con Maven (elige el paquete que quieras):

```bash
mvn -q -Dexec.mainClass=edu.universidad.hashing.basics.Main exec:java
mvn -q -Dexec.mainClass=edu.universidad.hashing.hashset.Main exec:java
mvn -q -Dexec.mainClass=edu.universidad.hashing.hashmap.Main exec:java
mvn -q -Dexec.mainClass=edu.universidad.hashing.linkedhashmap.Main exec:java
mvn -q -Dexec.mainClass=edu.universidad.hashing.hashtable.Main exec:java
mvn -q -Dexec.mainClass=edu.universidad.hashing.concurrent.Main exec:java
mvn -q -Dexec.mainClass=edu.universidad.hashing.identityhashmap.Main exec:java
mvn -q -Dexec.mainClass=edu.universidad.hashing.weakhashmap.Main exec:java
mvn -q -Dexec.mainClass=edu.universidad.hashing.treemap.Main exec:java
mvn -q -Dexec.mainClass=edu.universidad.hashing.custom.Main exec:java
mvn -q -Dexec.mainClass=edu.universidad.hashing.caffeine.Main exec:java
mvn -q -Dexec.mainClass=edu.universidad.hashing.ordercomparison.Main exec:java
```

## Notas de estudio

- `HashMap` permite claves y valores `null`; `Hashtable` no.
- `ConcurrentHashMap` permite actualizaciones seguras desde multiples hilos.
- `LinkedHashMap` conserva orden de insercion y puede simular LRU.
- `IdentityHashMap` usa `==` en vez de `equals`.
- `WeakHashMap` elimina entradas cuando las claves quedan sin referencias fuertes.
- `TreeMap` ordena por clave (no es hash, pero es Map ordenado).
- Caffeine es una cache moderna de alto rendimiento.

## Usos comunes

- Conteo de frecuencias y diccionarios rapidos.
- Caches locales (por ejemplo, con Caffeine).
- Eliminacion de duplicados y pruebas de pertenencia.
- Rangos ordenados con `TreeMap` cuando se requiere orden.
