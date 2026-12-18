# Tarea 2. Gestor de playlist musical con lista enlazada simple

**Alumno:** Jordi Uriel de la Luz Martínez · **Matrícula:** BIN26620076

## Flujo del programa

El programa modela una playlist con una lista enlazada simple: cada canción vive en un nodo que apunta al siguiente. Desde un menú interactivo se pueden agregar canciones al inicio, al final o entre nodos, buscar por título o artista, eliminar por id o título, avanzar a la siguiente canción y consultar la duración total, cuidando los casos borde de lista vacía, un solo elemento, cabeza y cola.

## Pasos

1. Se crea la lista de reproducción vacía.
2. El usuario elige una operación del menú.
3. La operación recorre los nodos necesarios y actualiza los enlaces.
4. Se muestra el resultado y el menú vuelve a aparecer hasta salir.

## Cómo ejecutarlo

```bash
javac *.java
java Main
```

Para correr las pruebas automáticas:

```bash
java Pruebas
```

## Resultados esperados

Las 23 pruebas automáticas pasan: inserción al inicio, al final y entre nodos, búsqueda con posiciones, eliminación cuidando cabeza y cola, avance de canción y duración total.
