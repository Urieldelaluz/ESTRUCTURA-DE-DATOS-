# Tarea 3. Validador de registros y modelado de entidades

**Alumno:** Jordi Uriel de la Luz Martínez · **Matrícula:** BIN26620076

## Flujo del programa

El programa modela lecturas de sensores ambientales con la clase `RegistroSensor`, eligiendo el tipo primitivo adecuado para cada atributo (`int`, `double`, `boolean`, `char`) y contrastándolo con objetos como `String`. Los registros se agrupan en un arreglo y se validan con reglas de rango, datos faltantes, formato de fecha y rechazo de valores `NaN`.

## Pasos

1. Se crean los registros de prueba, válidos e inválidos.
2. Cada registro se valida regla por regla.
3. Se reporta si es válido o el motivo del rechazo.
4. Se calcula la temperatura promedio de los registros válidos.

## Cómo ejecutarlo

```bash
javac *.java
java ValidadorRegistros
```

## Resultados esperados

De los 7 casos de prueba, 2 son válidos y 5 inválidos, uno por tipo de error, con una temperatura promedio de 27.00 °C entre los válidos.
