# Tarea 3 de Estructura de Datos — Matriz de calificaciones 5 × 4

**Alumna:** Martínez Zúñiga Guadalupe Andrea  
**Matrícula:** BJ26620319  
**Grupo:** Inteligencia Artificial y Big Data B  
**Catedrático:** Arturo Caballero Altamirano

## Descripción del algoritmo

Programa en Java que guarda las calificaciones de 5 estudiantes en 4 materias en una matriz `double[5][4]`, muestra la tabla, calcula el promedio por estudiante y por materia, y localiza la calificación más alta y la más baja indicando estudiante y materia. Sin entrada (o con el argumento `ejemplo`) usa datos de ejemplo.

## Diagrama de flujo

```mermaid
flowchart TD
    S0["Inicio"]
    S1["¿Hay entrada? Si no, cargar datos de ejemplo"]
    S2["Pedir materias, estudiantes y calificaciones"]
    S3["Mostrar la tabla 5 × 4"]
    S4["Promedio por estudiante (filas)"]
    S5["Promedio por materia (columnas)"]
    S6["Buscar calificación mayor y menor"]
    S7["Fin"]
    S0 --> S1
    S1 --> S2
    S2 --> S3
    S3 --> S4
    S4 --> S5
    S5 --> S6
    S6 --> S7
```

## Complejidad algorítmica

Recorrer la matriz completa cuesta O(5 × 4) = O(n·m) en general; con tamaño fijo es constante. Memoria: O(n·m).

## Cómo compilar y ejecutar

```bash
javac MatrizCalificaciones.java
java MatrizCalificaciones ejemplo
java MatrizCalificaciones   # pide materias, estudiantes y calificaciones
```

## Ejemplo de salida

```text
=== MATRIZ DE CALIFICACIONES (datos de ejemplo) ===
Estudiante    Matematicas    Programacion   Ingles         Historia
Ana           9.0            10.0           8.5            9.5
Bruno         7.5            8.0            7.0            8.5
Carla         10.0           9.5            9.0            8.0
Diego         6.5            7.0            8.0            7.5
Elena         8.5            9.0            10.0           9.0

Promedio por estudiante:
  Ana        9.25
  Bruno      7.75
  Carla      9.13
  Diego      7.25
  Elena      9.13

Promedio por materia:
  Matematicas     8.30
  Programacion    8.50
  Ingles          8.50
  Historia        8.40

Calificacion mas alta: 10.0 (Ana en Programacion)
Calificacion mas baja: 6.5 (Diego en Matematicas)
```
