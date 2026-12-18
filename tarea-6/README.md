# Tarea 6. Gestor de atención, impresión y buffer de eventos

**Alumno:** Jordi Uriel de la Luz Martínez · **Matrícula:** BIN26620076

## Flujo del programa

El programa simula colas de atención e impresión comparando cuatro implementaciones: cola lineal con arreglo, que desperdicia las posiciones liberadas al frente; cola circular, que reutiliza posiciones con índices módulo capacidad; cola enlazada, sin capacidad fija; y una deque para tareas urgentes al frente y normales al final. En cada paso se muestran frente, fin, tamaño y elementos almacenados.

## Pasos

1. Se encolan elementos y se atiende desde el frente.
2. La cola lineal rechaza nuevos elementos aunque queden posiciones libres al inicio.
3. La cola circular reutiliza esas posiciones con aritmética módulo.
4. La cola enlazada y la deque operan sin límite de capacidad.

## Cómo ejecutarlo

```bash
javac *.java
java Main
```

## Resultados esperados

La cola lineal rechaza el elemento F teniendo dos posiciones libres, mientras la circular reutiliza las posiciones 0, 1 y 2 y termina con el orden lógico D, E, F, G, H.
