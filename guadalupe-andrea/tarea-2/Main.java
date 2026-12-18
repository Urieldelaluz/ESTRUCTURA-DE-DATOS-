import java.util.Scanner;

/**
 * Gestor de playlist musical con lista enlazada simple (CRUD).
 * Tarea 2 de Estructura de Datos.
 * Alumna: Martinez Zuniga Guadalupe Andrea - Matricula: BJ26620319
 *
 * Uso:
 *   java Main           -> menu interactivo
 *   java Main pruebas   -> casos de prueba automaticos, sin entrada manual
 */
public class Main {
    private static int siguienteId = 1;

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("pruebas")) {
            ejecutarPruebas();
        } else {
            ejecutarMenu();
        }
    }

    private static Cancion nuevaCancion(String titulo, String artista, int segundos) {
        return new Cancion(siguienteId++, titulo, artista, segundos);
    }

    /** Casos de prueba documentados: cubren CRUD y casos borde. */
    private static void ejecutarPruebas() {
        ListaReproduccion lista = new ListaReproduccion();

        System.out.println("=== GESTOR DE PLAYLIST MUSICAL (pruebas) ===");
        System.out.println("1) Eliminar en lista vacia: "
                + lista.eliminarPorTitulo("Nada") + " (esperado: false)");

        lista.insertarAlFinal(nuevaCancion("Amanecer", "Luna Rivera", 214));
        lista.insertarAlFinal(nuevaCancion("Ruta 66", "Los Caminantes", 187));
        lista.insertarAlFinal(nuevaCancion("Mar Abierto", "Sofia Mar", 243));
        System.out.println("\n2) Lista inicial (3 canciones al final):");
        lista.mostrar();

        lista.insertarAlInicio(nuevaCancion("Intro Solar", "Luna Rivera", 95));
        System.out.println("\n3) Despues de insertar 'Intro Solar' al inicio:");
        lista.mostrar();

        lista.insertarDespuesDe("Ruta 66",
                nuevaCancion("Gasolina y Sal", "Los Caminantes", 201));
        System.out.println("\n4) Despues de insertar entre nodos, tras 'Ruta 66':");
        lista.mostrar();

        System.out.println("\n5) Buscar 'Mar Abierto': posicion "
                + lista.buscar("Mar Abierto") + " (esperado: 5)");
        System.out.println("   Buscar artista 'Luna Rivera': posicion "
                + lista.buscar("Luna Rivera") + " (esperado: 1)");
        System.out.println("   Buscar 'Inexistente': " + lista.buscar("Inexistente")
                + " (esperado: -1)");

        System.out.println("\n6) Reproduciendo: " + lista.cancionActual());
        System.out.println("   Siguiente: " + lista.siguienteCancion());
        System.out.println("   Siguiente: " + lista.siguienteCancion());

        lista.eliminarPorTitulo("Intro Solar");
        System.out.println("\n7) Despues de eliminar la cabecera ('Intro Solar'):");
        lista.mostrar();

        lista.eliminarPorId(3);
        System.out.println("\n8) Despues de eliminar por id 3 ('Mar Abierto', la cola):");
        lista.mostrar();

        System.out.println("\nDuracion total acumulada: "
                + lista.duracionTotalFormateada() + " ("
                + lista.duracionTotalSegundos() + " segundos)");

        // Caso borde: eliminar hasta dejar un solo elemento y luego vaciar.
        lista.eliminarPorTitulo("Amanecer");
        lista.eliminarPorTitulo("Ruta 66");
        System.out.println("\n9) Queda un solo elemento:");
        lista.mostrar();
        lista.eliminarPorTitulo("Gasolina y Sal");
        System.out.println("10) Lista vaciada por completo:");
        lista.mostrar();
    }

    private static void ejecutarMenu() {
        Scanner sc = new Scanner(System.in);
        ListaReproduccion lista = new ListaReproduccion();
        int opcion;
        do {
            System.out.println("\n=== GESTOR DE PLAYLIST MUSICAL ===");
            System.out.println("1. Agregar a la cola (al final)");
            System.out.println("2. Reproducir siguiente (al inicio)");
            System.out.println("3. Insertar despues de una cancion");
            System.out.println("4. Buscar por titulo o artista");
            System.out.println("5. Eliminar por titulo");
            System.out.println("6. Avanzar a la siguiente cancion");
            System.out.println("7. Mostrar lista y duracion total");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcion = leerEntero(sc);
            switch (opcion) {
                case 1:
                    lista.insertarAlFinal(pedirCancion(sc));
                    System.out.println("Cancion agregada a la cola.");
                    break;
                case 2:
                    lista.insertarAlInicio(pedirCancion(sc));
                    System.out.println("Cancion puesta como siguiente.");
                    break;
                case 3:
                    System.out.print("Titulo de la cancion tras la cual insertar: ");
                    String referencia = sc.nextLine();
                    Cancion nueva = pedirCancion(sc);
                    if (lista.insertarDespuesDe(referencia, nueva)) {
                        System.out.println("Cancion insertada.");
                    } else {
                        System.out.println("No se encontro '" + referencia + "'.");
                    }
                    break;
                case 4:
                    System.out.print("Titulo o artista a buscar: ");
                    String texto = sc.nextLine();
                    int posicion = lista.buscar(texto);
                    System.out.println(posicion == -1
                            ? "No se encontro en la lista."
                            : "Esta en la posicion " + posicion + ".");
                    break;
                case 5:
                    System.out.print("Titulo a eliminar: ");
                    String titulo = sc.nextLine();
                    System.out.println(lista.eliminarPorTitulo(titulo)
                            ? "Cancion eliminada."
                            : "No se encontro '" + titulo + "'.");
                    break;
                case 6:
                    Cancion siguiente = lista.siguienteCancion();
                    System.out.println(siguiente == null
                            ? "Ya no hay mas canciones."
                            : "Ahora suena: " + siguiente);
                    break;
                case 7:
                    lista.mostrar();
                    break;
                case 0:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
        sc.close();
    }

    private static Cancion pedirCancion(Scanner sc) {
        System.out.print("Titulo: ");
        String titulo = sc.nextLine();
        System.out.print("Artista: ");
        String artista = sc.nextLine();
        System.out.print("Duracion en segundos: ");
        int segundos = leerEntero(sc);
        return nuevaCancion(titulo, artista, segundos);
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
