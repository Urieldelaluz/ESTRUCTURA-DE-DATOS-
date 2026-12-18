// Clase principal: crea los objetos y ejecuta el programa.
public class Main {

    public static void main(String[] args) {

        // Se crean objetos de las tres clases hijas.
        Estudiante estudiante = new Estudiante(
                "Jordi Uriel de la Luz Martínez", 20, "Colegio Anáhuac",
                "jordi@ejemplo.com", "A001", 9.2);
        estudiante.agregarMateria("Estructura de Datos");
        estudiante.agregarMateria("Álgebra Lineal");
        estudiante.agregarMateria("Cálculo Diferencial e Integral");

        Profesor profesor = new Profesor(
                "Arturo Caballero Altamirano", 45, "Colegio Anáhuac",
                "profesor@ejemplo.com", "Estructura de Datos");
        profesor.agregarGrupo("3A");
        profesor.agregarGrupo("3B");
        profesor.asignarHorario("3A", "Lunes 8:00");
        profesor.asignarHorario("3B", "Martes 10:00");

        EmpleadoAdministrativo administrativo = new EmpleadoAdministrativo(
                "Laura Méndez", 35, "Colegio Anáhuac",
                "laura@ejemplo.com", "Control Escolar");
        administrativo.agregarPermiso("consultar");
        administrativo.agregarPermiso("registrar");
        administrativo.agregarPermiso("consultar"); // Repetido: no se duplica.

        // Encapsulamiento en acción: el promedio se modifica
        // con el setter y se lee con el getter.
        estudiante.setPromedio(9.4);
        System.out.println("Promedio actualizado: " + estudiante.getPromedio());
        System.out.println();

        // Polimorfismo: los objetos se guardan en variables
        // de la clase padre (Persona), pero cada uno conserva
        // el comportamiento de su clase hija.
        Persona[] personas = {estudiante, profesor, administrativo};

        // Ciclo for que ejecuta el método en todos los objetos:
        // la misma llamada produce un resultado distinto
        // según la clase real de cada objeto.
        for (Persona persona : personas) {
            persona.mostrarDatos();
            persona.realizarActividad();
            System.out.println("---");
        }

        // Colecciones utilizadas en las clases.
        System.out.println("Materias (ArrayList): " + estudiante.getMaterias());
        System.out.println("Grupos (LinkedList): " + profesor.getGrupos());
        System.out.println("Horarios (HashMap): " + profesor.getHorarios());
        System.out.println("Permisos (HashSet): " + administrativo.getPermisos());
        System.out.println();

        mostrarTiposDeDatos();
    }

    // Variables primitivas y no primitivas (clases envolventes)
    // intercaladas: cada par representa el mismo dato.
    // Se recorren 8 tipos distintos.
    public static void mostrarTiposDeDatos() {
        System.out.println("Tipos primitivos y no primitivos:");

        int edadPrimitiva = 20;                 // Primitivo
        Integer edadObjeto = 20;                // No primitivo (envolvente)

        double promedioPrimitivo = 9.4;         // Primitivo
        Double promedioObjeto = 9.4;            // No primitivo

        boolean inscritoPrimitivo = true;       // Primitivo
        Boolean inscritoObjeto = true;          // No primitivo

        char grupoPrimitivo = 'A';              // Primitivo
        Character grupoObjeto = 'A';            // No primitivo

        long matriculaPrimitiva = 2026001L;     // Primitivo
        Long matriculaObjeto = 2026001L;        // No primitivo

        float estaturaPrimitiva = 1.72f;        // Primitivo
        Float estaturaObjeto = 1.72f;           // No primitivo

        byte semestrePrimitivo = 3;             // Primitivo
        Byte semestreObjeto = 3;                // No primitivo

        short creditosPrimitivos = 120;         // Primitivo
        Short creditosObjeto = 120;             // No primitivo

        // Se imprimen los pares para comparar ambos tipos.
        System.out.println("int / Integer: " + edadPrimitiva + " / " + edadObjeto);
        System.out.println("double / Double: " + promedioPrimitivo + " / " + promedioObjeto);
        System.out.println("boolean / Boolean: " + inscritoPrimitivo + " / " + inscritoObjeto);
        System.out.println("char / Character: " + grupoPrimitivo + " / " + grupoObjeto);
        System.out.println("long / Long: " + matriculaPrimitiva + " / " + matriculaObjeto);
        System.out.println("float / Float: " + estaturaPrimitiva + " / " + estaturaObjeto);
        System.out.println("byte / Byte: " + semestrePrimitivo + " / " + semestreObjeto);
        System.out.println("short / Short: " + creditosPrimitivos + " / " + creditosObjeto);
    }
}
