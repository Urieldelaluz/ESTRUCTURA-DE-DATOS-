# Tarea 2 de Estructura de Datos — Gestor de playlist musical (lista enlazada simple y CRUD)

**Alumna:** Martínez Zúñiga Guadalupe Andrea  
**Matrícula:** BJ26620319  
**Grupo:** Inteligencia Artificial y Big Data B  
**Catedrático:** Arturo Caballero Altamirano

## Descripción del algoritmo

Lista enlazada simple construida desde cero con clases `Cancion`, `Nodo`, `ListaReproduccion` y `Main`. La lista mantiene referencias explícitas a cabeza y cola, inserta al inicio («Reproducir siguiente»), al final («Agregar a la cola») y después de una canción, busca por título o artista indicando la posición, elimina por id o título cuidando lista vacía, único elemento, cabeza y cola, avanza a la siguiente canción y calcula la duración total. Incluye menú interactivo y modo de pruebas automáticas.

## Diagrama de flujo

```mermaid
flowchart TD
    S0["Inicio"]
    S1["Crear lista vacía (cabeza = cola = null)"]
    S2["Insertar canciones al inicio, al final o entre nodos"]
    S3["Buscar por título o artista"]
    S4["Eliminar por id o título revisando casos borde"]
    S5["Avanzar a la siguiente canción"]
    S6["Mostrar lista y duración total"]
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

Insertar al inicio y al final: O(1), porque se usan las referencias a cabeza y cola. Insertar después de una canción, buscar, eliminar y sumar la duración: O(n), porque hay que recorrer la lista. Memoria: O(n).

## Cómo compilar y ejecutar

```bash
javac Cancion.java Nodo.java ListaReproduccion.java Main.java
java Main pruebas   # casos de prueba sin entrada manual
java Main           # menú interactivo
```

## Ejemplo de salida

```text
=== GESTOR DE PLAYLIST MUSICAL (pruebas) ===
1) Eliminar en lista vacia: false (esperado: false)

2) Lista inicial (3 canciones al final):
 -> 1. [1] Amanecer - Luna Rivera (3:34)
    2. [2] Ruta 66 - Los Caminantes (3:07)
    3. [3] Mar Abierto - Sofia Mar (4:03)
Total: 3 canciones, 10:44 de musica.

3) Despues de insertar 'Intro Solar' al inicio:
    1. [4] Intro Solar - Luna Rivera (1:35)
 -> 2. [1] Amanecer - Luna Rivera (3:34)
    3. [2] Ruta 66 - Los Caminantes (3:07)
    4. [3] Mar Abierto - Sofia Mar (4:03)
Total: 4 canciones, 12:19 de musica.

4) Despues de insertar entre nodos, tras 'Ruta 66':
    1. [4] Intro Solar - Luna Rivera (1:35)
 -> 2. [1] Amanecer - Luna Rivera (3:34)
    3. [2] Ruta 66 - Los Caminantes (3:07)
    4. [5] Gasolina y Sal - Los Caminantes (3:21)
    5. [3] Mar Abierto - Sofia Mar (4:03)
Total: 5 canciones, 15:40 de musica.

5) Buscar 'Mar Abierto': posicion 5 (esperado: 5)
   Buscar artista 'Luna Rivera': posicion 1 (esperado: 1)
   Buscar 'Inexistente': -1 (esperado: -1)

6) Reproduciendo: [1] Amanecer - Luna Rivera (3:34)
   Siguiente: [2] Ruta 66 - Los Caminantes (3:07)
   Siguiente: [5] Gasolina y Sal - Los Caminantes (3:21)

7) Despues de eliminar la cabecera ('Intro Solar'):
    1. [1] Amanecer - Luna Rivera (3:34)
    2. [2] Ruta 66 - Los Caminantes (3:07)
 -> 3. [5] Gasolina y Sal - Los Caminantes (3:21)
    4. [3] Mar Abierto - Sofia Mar (4:03)
Total: 4 canciones, 14:05 de musica.

8) Despues de eliminar por id 3 ('Mar Abierto', la cola):
    1. [1] Amanecer - Luna Rivera (3:34)
    2. [2] Ruta 66 - Los Caminantes (3:07)
 -> 3. [5] Gasolina y Sal - Los Caminantes (3:21)
Total: 3 canciones, 10:02 de musica.

Duracion total acumulada: 10:02 (602 segundos)

9) Queda un solo elemento:
 -> 1. [5] Gasolina y Sal - Los Caminantes (3:21)
Total: 1 canciones, 3:21 de musica.
10) Lista vaciada por completo:
La lista de reproduccion esta vacia.
```
