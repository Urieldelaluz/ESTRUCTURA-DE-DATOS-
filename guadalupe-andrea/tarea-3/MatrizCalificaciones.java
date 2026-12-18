import java.util.Scanner;

/**
 * Tarea 3 de Estructura de Datos: matriz de calificaciones de
 * 5 estudiantes por 4 materias.
 * Alumna: Martinez Zuniga Guadalupe Andrea - Matricula: BJ26620319
 *
 * Si el programa no recibe entrada (o se ejecuta con el argumento
 * "ejemplo"), trabaja con datos de ejemplo para poder probarlo.
 */
public class MatrizCalificaciones {
    private static final int ESTUDIANTES = 5;
    private static final int MATERIAS = 4;

    public static void main(String[] args) {
        String[] estudiantes = new String[ESTUDIANTES];
        String[] materias = new String[MATERIAS];
        double[][] calificaciones = new double[ESTUDIANTES][MATERIAS];

        Scanner sc = new Scanner(System.in);
        boolean modoEjemplo = (args.length > 0 && args[0].equalsIgnoreCase("ejemplo"))
                || !sc.hasNext();

        if (modoEjemplo) {
            cargarDatosDeEjemplo(estudiantes, materias, calificaciones);
            System.out.println("=== MATRIZ DE CALIFICACIONES (datos de ejemplo) ===");
        } else {
            pedirDatos(sc, estudiantes, materias, calificaciones);
            System.out.println("\n=== MATRIZ DE CALIFICACIONES ===");
        }
        sc.close();

        mostrarTabla(estudiantes, materias, calificaciones);
        mostrarPromediosPorEstudiante(estudiantes, calificaciones);
        mostrarPromediosPorMateria(materias, calificaciones);
        mostrarExtremos(estudiantes, materias, calificaciones);
    }

    private static void cargarDatosDeEjemplo(String[] estudiantes, String[] materias,
                                             double[][] calificaciones) {
        String[] nombres = {"Ana", "Bruno", "Carla", "Diego", "Elena"};
        String[] nombresMaterias = {"Matematicas", "Programacion", "Ingles", "Historia"};
        double[][] datos = {
            {9.0, 10.0, 8.5, 9.5},
            {7.5, 8.0, 7.0, 8.5},
            {10.0, 9.5, 9.0, 8.0},
            {6.5, 7.0, 8.0, 7.5},
            {8.5, 9.0, 10.0, 9.0}
        };
        System.arraycopy(nombres, 0, estudiantes, 0, ESTUDIANTES);
        System.arraycopy(nombresMaterias, 0, materias, 0, MATERIAS);
        for (int i = 0; i < ESTUDIANTES; i++) {
            System.arraycopy(datos[i], 0, calificaciones[i], 0, MATERIAS);
        }
    }

    private static void pedirDatos(Scanner sc, String[] estudiantes, String[] materias,
                                   double[][] calificaciones) {
        for (int j = 0; j < MATERIAS; j++) {
            System.out.print("Nombre de la materia " + (j + 1) + ": ");
            materias[j] = sc.nextLine();
        }
        for (int i = 0; i < ESTUDIANTES; i++) {
            System.out.print("\nNombre del estudiante " + (i + 1) + ": ");
            estudiantes[i] = sc.nextLine();
            for (int j = 0; j < MATERIAS; j++) {
                calificaciones[i][j] = pedirCalificacion(sc, materias[j]);
            }
        }
    }

    private static double pedirCalificacion(Scanner sc, String materia) {
        double valor;
        do {
            System.out.print("  Calificacion en " + materia + " (0 a 10): ");
            while (!sc.hasNextDouble()) {
                sc.nextLine();
                System.out.print("  Escribe un numero entre 0 y 10: ");
            }
            valor = sc.nextDouble();
            sc.nextLine(); // consumir el salto de linea
            if (valor < 0 || valor > 10) {
                System.out.println("  La calificacion debe estar entre 0 y 10.");
            }
        } while (valor < 0 || valor > 10);
        return valor;
    }

    private static void mostrarTabla(String[] estudiantes, String[] materias,
                                     double[][] calificaciones) {
        System.out.printf("%-14s", "Estudiante");
        for (String materia : materias) {
            System.out.printf("%-15s", materia);
        }
        System.out.println();
        for (int i = 0; i < ESTUDIANTES; i++) {
            System.out.printf("%-14s", estudiantes[i]);
            for (int j = 0; j < MATERIAS; j++) {
                System.out.printf("%-15.1f", calificaciones[i][j]);
            }
            System.out.println();
        }
    }

    private static void mostrarPromediosPorEstudiante(String[] estudiantes,
                                                      double[][] calificaciones) {
        System.out.println("\nPromedio por estudiante:");
        for (int i = 0; i < ESTUDIANTES; i++) {
            double suma = 0;
            for (int j = 0; j < MATERIAS; j++) {
                suma += calificaciones[i][j];
            }
            System.out.printf("  %-10s %.2f%n", estudiantes[i], suma / MATERIAS);
        }
    }

    private static void mostrarPromediosPorMateria(String[] materias,
                                                   double[][] calificaciones) {
        System.out.println("\nPromedio por materia:");
        for (int j = 0; j < MATERIAS; j++) {
            double suma = 0;
            for (int i = 0; i < ESTUDIANTES; i++) {
                suma += calificaciones[i][j];
            }
            System.out.printf("  %-15s %.2f%n", materias[j], suma / ESTUDIANTES);
        }
    }

    private static void mostrarExtremos(String[] estudiantes, String[] materias,
                                        double[][] calificaciones) {
        double mayor = calificaciones[0][0];
        double menor = calificaciones[0][0];
        int filaMayor = 0, colMayor = 0, filaMenor = 0, colMenor = 0;
        for (int i = 0; i < ESTUDIANTES; i++) {
            for (int j = 0; j < MATERIAS; j++) {
                if (calificaciones[i][j] > mayor) {
                    mayor = calificaciones[i][j];
                    filaMayor = i;
                    colMayor = j;
                }
                if (calificaciones[i][j] < menor) {
                    menor = calificaciones[i][j];
                    filaMenor = i;
                    colMenor = j;
                }
            }
        }
        System.out.printf("%nCalificacion mas alta: %.1f (%s en %s)%n",
                mayor, estudiantes[filaMayor], materias[colMayor]);
        System.out.printf("Calificacion mas baja: %.1f (%s en %s)%n",
                menor, estudiantes[filaMenor], materias[colMenor]);
    }
}
