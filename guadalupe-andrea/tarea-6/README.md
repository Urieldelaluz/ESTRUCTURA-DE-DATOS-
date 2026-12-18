# Tarea 6 de Estructura de Datos — Gestor de atención a clientes con cola Queue

**Alumna:** Martínez Zúñiga Guadalupe Andrea  
**Matrícula:** BJ26620319  
**Grupo:** Inteligencia Artificial y Big Data B  
**Catedrático:** Arturo Caballero Altamirano

## Descripción del algoritmo

Gestor de atención con una cola `Queue` (`LinkedList`): registra clientes con `offer`, muestra la espera en orden, permite agregar clientes adicionales desde un menú y atiende uno por uno con `poll`, indicando el cliente atendido y cuántos quedan, hasta el mensaje final. Sin entrada usa clientes de ejemplo y simula agregar uno más.

## Diagrama de flujo

```mermaid
flowchart TD
    S0["Inicio"]
    S1["Registrar clientes y encolarlos (offer)"]
    S2["Mostrar espera en orden"]
    S3["Menú: ¿agregar cliente adicional?"]
    S4["Atender uno por uno (poll) y contar restantes"]
    S5["Mensaje: todos atendidos"]
    S6["Fin"]
    S0 --> S1
    S1 --> S2
    S2 --> S3
    S3 --> S4
    S4 --> S5
    S5 --> S6
```

## Complejidad algorítmica

`offer` y `poll`: O(1). Mostrar la espera: O(n). Memoria: O(n).

## Cómo compilar y ejecutar

```bash
javac GestorAtencionClientes.java
java GestorAtencionClientes ejemplo
java GestorAtencionClientes   # pide número y nombres de clientes
```

## Ejemplo de salida

```text
=== GESTOR DE ATENCION A CLIENTES ===
(Datos de ejemplo: 4 clientes)

Clientes en espera (en orden de atencion):
  1. Mariana
  2. Jorge
  3. Lucia
  4. Pedro

Menu: se agrega un cliente adicional (Sofia).

Clientes en espera (en orden de atencion):
  1. Mariana
  2. Jorge
  3. Lucia
  4. Pedro
  5. Sofia

=== ATENCION DE CLIENTES ===
Atendiendo a: Mariana | Quedan en espera: 4
Atendiendo a: Jorge | Quedan en espera: 3
Atendiendo a: Lucia | Quedan en espera: 2
Atendiendo a: Pedro | Quedan en espera: 1
Atendiendo a: Sofia | Quedan en espera: 0

Todos los clientes fueron atendidos. La cola quedo vacia.
```
