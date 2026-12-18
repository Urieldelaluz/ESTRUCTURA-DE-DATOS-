# Tarea 4 de Estructura de Datos — Lista de reproducción con LinkedList

**Alumna:** Martínez Zúñiga Guadalupe Andrea  
**Matrícula:** BJ26620319  
**Grupo:** Inteligencia Artificial y Big Data B  
**Catedrático:** Arturo Caballero Altamirano

## Descripción del algoritmo

Lista de reproducción usando `java.util.LinkedList` con objetos `Cancion` (título y artista): crea 5 canciones, las muestra, agrega una al inicio con `addFirst` y otra al final con `addLast`, elimina una por nombre con un iterador y recorre la lista simulando la reproducción hasta mostrar la lista final.

## Diagrama de flujo

```mermaid
flowchart TD
    S0["Inicio"]
    S1["Crear LinkedList con 5 canciones"]
    S2["Mostrar la lista"]
    S3["addFirst y addLast"]
    S4["Eliminar una canción por nombre"]
    S5["Recorrer simulando reproducción/siguiente"]
    S6["Mostrar lista final"]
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

`addFirst` y `addLast`: O(1). Eliminar por nombre y recorrer: O(n). Memoria: O(n).

## Cómo compilar y ejecutar

```bash
javac Cancion.java ListaReproduccionLinkedList.java
java ListaReproduccionLinkedList
```

## Ejemplo de salida

```text
=== LISTA DE REPRODUCCION INICIAL ===
1. Amanecer - Luna Rivera
2. Ruta 66 - Los Caminantes
3. Mar Abierto - Sofia Mar
4. Neon y Polvo - DJ Prisma
5. Casa de Papel - Trio Andante
Total de canciones: 5

=== DESPUES DE AGREGAR AL INICIO Y AL FINAL ===
1. Intro Solar - Luna Rivera
2. Amanecer - Luna Rivera
3. Ruta 66 - Los Caminantes
4. Mar Abierto - Sofia Mar
5. Neon y Polvo - DJ Prisma
6. Casa de Papel - Trio Andante
7. Ultimo Tren - Trio Andante
Total de canciones: 7

Se elimino 'Neon y Polvo': true

=== SIMULACION DE REPRODUCCION ===
Reproduciendo: Intro Solar - Luna Rivera
  -> Siguiente en la lista...
Reproduciendo: Amanecer - Luna Rivera
  -> Siguiente en la lista...
Reproduciendo: Ruta 66 - Los Caminantes
  -> Siguiente en la lista...
Reproduciendo: Mar Abierto - Sofia Mar
  -> Siguiente en la lista...
Reproduciendo: Casa de Papel - Trio Andante
  -> Siguiente en la lista...
Reproduciendo: Ultimo Tren - Trio Andante
  -> Fin de la lista de reproduccion.

=== LISTA FINAL ===
1. Intro Solar - Luna Rivera
2. Amanecer - Luna Rivera
3. Ruta 66 - Los Caminantes
4. Mar Abierto - Sofia Mar
5. Casa de Papel - Trio Andante
6. Ultimo Tren - Trio Andante
Total de canciones: 6
```
