# hashing.basics

Tema: hashing basico. Muestra hashCode y una funcion hash simple con modulo.

## Definicion

El hashing transforma una clave en un indice mediante una funcion hash para ubicarla en una tabla.

## Teoria breve

Un buen hash distribuye claves para reducir colisiones. En ejemplos academicos se usa el modulo del tamano de la tabla para visualizar la distribucion.

## Explicacion del ejercicio

Se compara el `hashCode` de cadenas y se aplica una funcion hash simple `clave % tamanoTabla` para ver en que indice cae cada clave.

## Ejecutar

```bash
mvn -q -Dexec.mainClass=edu.universidad.hashing.basics.Main exec:java
```

## Usos comunes

- Indexacion simple en tablas y dispersion de claves.
- Demostraciones academicas de colisiones y distribucion.
