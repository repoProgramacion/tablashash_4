# hashing.custom

Tema: claves personalizadas. hashCode y equals consistentes, colisiones.

## Definicion

Una clave personalizada debe definir `equals` y `hashCode` de forma consistente.

## Teoria breve

Si `equals` dice que dos objetos son iguales, su `hashCode` debe ser el mismo; un mal hash incrementa colisiones.

## Explicacion del ejercicio

Se comparan claves bien definidas con una clave de hash constante para ilustrar colisiones.

## Ejecutar

```bash
mvn -q -Dexec.mainClass=edu.universidad.hashing.custom.Main exec:java
```

## Usos comunes

- Mapas con entidades de dominio como clave.
- Modelado de llaves compuestas (id + nombre, etc.).
