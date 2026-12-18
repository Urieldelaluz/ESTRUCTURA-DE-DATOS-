# Tarea 5 de Estructura de Datos — Historial de navegador con pila LIFO

**Alumna:** Martínez Zúñiga Guadalupe Andrea  
**Matrícula:** BJ26620319  
**Grupo:** Inteligencia Artificial y Big Data B  
**Catedrático:** Arturo Caballero Altamirano

## Descripción del algoritmo

Historial de navegador con una pila (`Deque`/`ArrayDeque`): apila las páginas visitadas con `push`, muestra el historial de la más reciente a la más antigua, simula presionar «regresar» tres veces con `pop` indicando la página abandonada y la actual, y al final muestra la página actual y el resto de la pila. Sin entrada usa páginas de ejemplo; en modo interactivo se escriben páginas hasta escribir `fin`.

## Diagrama de flujo

```mermaid
flowchart TD
    S0["Inicio"]
    S1["Apilar páginas visitadas (push)"]
    S2["Mostrar historial: reciente → antigua"]
    S3["Regresar: pop y mostrar abandonada/actual (×3)"]
    S4["Mostrar página actual y resto de la pila"]
    S5["Fin"]
    S0 --> S1
    S1 --> S2
    S2 --> S3
    S3 --> S4
    S4 --> S5
```

## Complejidad algorítmica

`push`, `pop` y `peek`: O(1). Mostrar el historial: O(n). Memoria: O(n).

## Cómo compilar y ejecutar

```bash
javac HistorialNavegador.java
java HistorialNavegador ejemplo
java HistorialNavegador   # escribe páginas y termina con: fin
```

## Ejemplo de salida

```text
=== HISTORIAL DEL NAVEGADOR (ejemplo) ===
  1. github.com
  2. www.youtube.com
  3. es.wikipedia.org
  4. www.google.com
  5. plataformacan.com
  6. www.colegioanahuac.edu.mx

Regresar 1: se abandona github.com
  Pagina actual: www.youtube.com

Regresar 2: se abandona www.youtube.com
  Pagina actual: es.wikipedia.org

Regresar 3: se abandona es.wikipedia.org
  Pagina actual: www.google.com

Pagina actual: www.google.com
Resto de la pila (de la mas reciente a la mas antigua):
  1. www.google.com
  2. plataformacan.com
  3. www.colegioanahuac.edu.mx
```
