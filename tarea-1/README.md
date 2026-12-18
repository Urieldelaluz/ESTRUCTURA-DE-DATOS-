# Tarea 1. Estructura de Datos

**Alumno:** Jordi Uriel de la Luz Martínez

Proyecto en Java (IntelliJ IDEA) que modela una comunidad escolar con una
clase padre y tres clases hijas.

## Clases

- `Persona` — clase padre con atributos privados, protegidos y públicos,
  getters y setters, y el método `realizarActividad()`.
- `Estudiante` — hereda de `Persona`; usa `ArrayList<String>` para sus materias.
- `Profesor` — hereda de `Persona`; usa `LinkedList<String>` para grupos y
  `HashMap<String, String>` para horarios.
- `EmpleadoAdministrativo` — hereda de `Persona`; usa `HashSet<String>`
  para permisos sin duplicados.
- `Main` — crea los objetos como tipo `Persona`, los recorre con un ciclo
  `for` (polimorfismo) y muestra 8 pares de tipos primitivos y envolventes.

## Conceptos demostrados

Herencia, polimorfismo, encapsulamiento, tipos primitivos y no primitivos,
y las colecciones `ArrayList`, `LinkedList`, `HashSet` y `HashMap`.
Todo el código está comentado.

## Ejecución

Abrir el proyecto en IntelliJ IDEA y ejecutar la clase `Main`
(los archivos fuente están en la carpeta `src`).
