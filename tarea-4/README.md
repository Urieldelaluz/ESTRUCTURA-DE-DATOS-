# Tarea 4. Comparador de ordenación clásica

Autor: Jordi Uriel de la Luz Martínez

Herramienta de consola en Java que ordena un catálogo de
1,000 registros con los tres algoritmos clásicos cuadráticos
—intercambio (burbuja), selección e inserción— y compara
sus comparaciones, movimientos y tiempo de ejecución.

## Flujo del programa

1. `Main` genera los cuatro escenarios de entrada: arreglo
   ordenado, inversamente ordenado, casi ordenado (10 parejas
   de vecinos intercambiadas) y aleatorio con semilla fija 42.
2. Para cada escenario, cada algoritmo ordena una copia del
   arreglo original, de modo que los tres parten de los
   mismos datos y la comparación es justa.
3. Cada clase de ordenación (`OrdenamientoBurbuja`,
   `OrdenamientoSeleccion`, `OrdenamientoInsercion`) lleva
   contadores explícitos de comparaciones y de movimientos
   (intercambios o desplazamientos) y devuelve un objeto
   `ResultadoOrdenamiento`.
4. `Main` verifica que cada resultado quede ordenado, mide
   el tiempo promedio de 20 ejecuciones tras un calentamiento
   de la JVM e imprime la tabla comparativa por escenario.

## Cómo se debe ejecutar

Requiere un JDK 8 o superior. En la carpeta del proyecto:

    javac *.java
    java Main

## Resultados esperados

Se imprime una tabla por escenario con comparaciones,
movimientos y tiempo. Los conteos son exactos y siempre los
mismos; por ejemplo, selección hace 499,500 comparaciones
en los cuatro escenarios, mientras inserción hace solo 1,008
en el escenario casi ordenado. El tiempo varía según el
equipo, pero inserción y burbuja tardan casi nada en los
escenarios ordenado y casi ordenado, y selección tarda
parecido en todos.
