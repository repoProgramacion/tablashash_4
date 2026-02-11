# hashing.hashtable

Tema: Hashtable. Mapa sincronizado (legado) que no permite null.

## Definicion

`Hashtable` es un `Map` sincronizado de la libreria legacy de Java.

## Teoria breve

Todas sus operaciones estan sincronizadas, lo que simplifica concurrencia pero suele ser mas lento que `ConcurrentHashMap`. No permite `null`.

## Explicacion del ejercicio

Se insertan pares clave-valor y se intenta insertar `null` para mostrar la excepcion.

## Ejecutar

```bash
mvn -q -Dexec.mainClass=edu.universidad.hashing.hashtable.Main exec:java
```

## Usos comunes

- Sistemas legacy que requieren compatibilidad.
- Escenarios simples con sincronizacion total.
