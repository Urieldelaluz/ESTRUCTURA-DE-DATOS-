import java.util.List;
import java.util.Scanner;

/** Menu interactivo del gestor de playlist musical. */
public class Main {
    private static final Scanner TECLADO = new Scanner(System.in);
    private static final ListaReproduccion LISTA = new ListaReproduccion();
    private static int siguienteId = 1;

    public static void main(String[] args) {
        // Canciones de ejemplo para probar de inmediato.
        agregarEjemplo("Bohemian Rhapsody", "Queen", 355);
        agregarEjemplo("Imagine", "John Lennon", 187);
        agregarEjemplo("Hotel California", "Eagles", 390);

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opcion: ");
            switch (opcion) {
                case 1 -> LISTA.mostrar();
                case 2 -> insertar(1);
                case 3 -> insertar(2);
                case 4 -> insertar(3);
                case 5 -> insertar(4);
                case 6 -> buscar(true);
                case 7 -> buscar(false);
                case 8 -> eliminar(true);
                case 9 -> eliminar(false);
                case 10 -> avanzar();
                case 0 -> System.out.println("Hasta luego.");
                default -> System.out.println("Opcion no valida.");
            }
            System.out.println();
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("=== Gestor de playlist musical ===");
        System.out.println("1. Mostrar lista");
        System.out.println("2. Reproducir siguiente (insertar al inicio)");
        System.out.println("3. Agregar a la cola (insertar al final)");
        System.out.println("4. Insertar en una posicion");
        System.out.println("5. Insertar despues de una cancion (por id)");
        System.out.println("6. Buscar por titulo");
        System.out.println("7. Buscar por artista");
        System.out.println("8. Eliminar por id");
        System.out.println("9. Eliminar por titulo");
        System.out.println("10. Avanzar a la siguiente cancion");
        System.out.println("0. Salir");
    }

    private static void agregarEjemplo(String titulo, String artista, int segundos) {
        LISTA.insertarAlFinal(new Cancion(siguienteId++, titulo, artista, segundos));
    }

    private static Cancion leerCancion() {
        System.out.print("Titulo: ");
        String titulo = TECLADO.nextLine();
        System.out.print("Artista: ");
        String artista = TECLADO.nextLine();
        int segundos = leerEntero("Duracion en segundos: ");
        return new Cancion(siguienteId++, titulo, artista, segundos);
    }

    private static void insertar(int modo) {
        try {
            Cancion cancion = leerCancion();
            boolean ok = switch (modo) {
                case 1 -> { LISTA.insertarAlInicio(cancion); yield true; }
                case 2 -> { LISTA.insertarAlFinal(cancion); yield true; }
                case 3 -> LISTA.insertarEnPosicion(cancion,
                        leerEntero("Posicion (1 = inicio): "));
                default -> LISTA.insertarDespuesDe(
                        leerEntero("Id de la cancion anterior: "), cancion);
            };
            System.out.println(ok ? "Cancion agregada: " + cancion
                                  : "No se pudo insertar: revisa la posicion o el id.");
        } catch (IllegalArgumentException e) {
            System.out.println("Datos no validos: " + e.getMessage());
        }
    }

    private static void buscar(boolean porTitulo) {
        System.out.print(porTitulo ? "Titulo a buscar: " : "Artista a buscar: ");
        String texto = TECLADO.nextLine();
        List<Integer> posiciones = porTitulo ? LISTA.buscarPorTitulo(texto)
                                             : LISTA.buscarPorArtista(texto);
        if (posiciones.isEmpty()) {
            System.out.println("Sin resultados para \"" + texto + "\".");
        } else {
            System.out.println("Encontrado en la(s) posicion(es): " + posiciones);
        }
    }

    private static void eliminar(boolean porId) {
        boolean ok;
        if (porId) {
            ok = LISTA.eliminarPorId(leerEntero("Id a eliminar: "));
        } else {
            System.out.print("Titulo a eliminar: ");
            ok = LISTA.eliminarPorTitulo(TECLADO.nextLine());
        }
        System.out.println(ok ? "Cancion eliminada." : "No se encontro la cancion.");
    }

    private static void avanzar() {
        Cancion siguiente = LISTA.avanzarSiguiente();
        if (siguiente == null) {
            System.out.println("La lista esta vacia.");
        } else {
            System.out.println("Ahora suena: " + siguiente);
            System.out.println("Duracion total de la lista: "
                    + LISTA.duracionTotalFormateada());
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(TECLADO.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Escribe un numero entero.");
            }
        }
    }
}
