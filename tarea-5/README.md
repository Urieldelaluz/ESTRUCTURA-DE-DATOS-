# Tarea 5. Evaluador de expresiones y editor con historial de deshacer

**Alumno:** Jordi Uriel de la Luz Martínez · **Matrícula:** BIN26620076

## Flujo del programa

El programa define la interfaz `Pila<T>` con dos implementaciones: `PilaVector`, con arreglo dinámico que crece según se necesita, y `PilaEnlazada`, con nodos sin capacidad fija. Con ellas valida paréntesis balanceados, convierte expresiones infijas a posfijas respetando precedencia y asociatividad, evalúa la expresión posfija controlando división entre cero y tokens inválidos, y mantiene un historial de deshacer (Undo) de cambios de texto usando la pila enlazada.

## Pasos

1. Se valida que los paréntesis y corchetes estén balanceados.
2. La expresión infija se convierte a posfija con una pila de operadores.
3. La expresión posfija se evalúa con una pila de operandos.
4. Los cambios de texto se guardan en el historial y se pueden deshacer.

## Cómo ejecutarlo

```bash
javac *.java
java Main
```

## Resultados esperados

Las 18 pruebas pasan, incluyendo expresiones válidas, expresiones mal formadas, división entre cero y pila vacía.
