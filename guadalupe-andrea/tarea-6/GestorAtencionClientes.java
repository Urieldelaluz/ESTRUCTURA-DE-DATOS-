import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/**
 * Tarea 6 de Estructura de Datos: gestor de atencion a clientes con
 * una cola Queue (primero en entrar, primero en salir).
 * Alumna: Martinez Zuniga Guadalupe Andrea - Matricula: BJ26620319
 *
 * Si no hay entrada (o se pasa el argumento "ejemplo"), trabaja con
 * clientes de ejemplo y simula agregar uno adicional desde el menu.
 */
public class GestorAtencionClientes {

    public static void main(String[] args) {
        Queue<String> cola = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        boolean modoEjemplo = (args.length > 0 && args[0].equalsIgnoreCase("ejemplo"))
                || !sc.hasNext();

        System.out.println("=== GESTOR DE ATENCION A CLIENTES ===");
        if (modoEjemplo) {
            String[] clientes = {"Mariana", "Jorge", "Lucia", "Pedro"};
            for (String cliente : clientes) {
                cola.offer(cliente);
            }
            System.out.println("(Datos de ejemplo: " + clientes.length + " clientes)");
            mostrarEspera(cola);
            System.out.println("\nMenu: se agrega un cliente adicional (Sofia).");
            cola.offer("Sofia");
            mostrarEspera(cola);
        } else {
            registrarClientes(sc, cola);
            mostrarEspera(cola);
            menuAgregar(sc, cola);
        }
        sc.close();

        atenderClientes(cola);
        System.out.println("\nTodos los clientes fueron atendidos. "
                + "La cola quedo vacia.");
    }

    private static void registrarClientes(Scanner sc, Queue<String> cola) {
        System.out.print("Numero de clientes que van a formarse: ");
        int numero = leerEntero(sc);
        for (int i = 1; i <= numero; i++) {
            System.out.print("Nombre del cliente " + i + ": ");
            cola.offer(sc.nextLine());
        }
    }

    /** Menu opcional para agregar clientes antes de empezar a atender. */
    private static void menuAgregar(Scanner sc, Queue<String> cola) {
        int opcion;
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Agregar un cliente adicional a la cola");
            System.out.println("2. Comenzar la atencion");
            System.out.print("Elige una opcion: ");
            opcion = leerEntero(sc);
            if (opcion == 1) {
                System.out.print("Nombre del cliente adicional: ");
                cola.offer(sc.nextLine());
                mostrarEspera(cola);
            } else if (opcion != 2) {
                System.out.println("Opcion no valida.");
            }
        } while (opcion != 2);
    }

    private static void mostrarEspera(Queue<String> cola) {
        System.out.println("\nClientes en espera (en orden de atencion):");
        if (cola.isEmpty()) {
            System.out.println("  (no hay clientes en espera)");
            return;
        }
        int posicion = 1;
        for (String cliente : cola) {
            System.out.println("  " + posicion + ". " + cliente);
            posicion++;
        }
    }

    /** Atiende con poll(): sale primero quien llego primero (FIFO). */
    private static void atenderClientes(Queue<String> cola) {
        System.out.println("\n=== ATENCION DE CLIENTES ===");
        while (!cola.isEmpty()) {
            String atendido = cola.poll();
            System.out.println("Atendiendo a: " + atendido
                    + " | Quedan en espera: " + cola.size());
        }
    }

    private static int leerEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.print("Escribe un numero entero: ");
        }
        int valor = sc.nextInt();
        sc.nextLine(); // consumir el salto de linea
        return valor;
    }
}
