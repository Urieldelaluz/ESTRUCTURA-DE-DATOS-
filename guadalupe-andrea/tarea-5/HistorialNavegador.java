import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

/**
 * Tarea 5 de Estructura de Datos: historial de navegador con una pila
 * LIFO (ultimo en entrar, primero en salir).
 * Alumna: Martinez Zuniga Guadalupe Andrea - Matricula: BJ26620319
 *
 * Escribe las paginas visitadas una por una y termina con "fin".
 * Si no hay entrada (o se pasa el argumento "ejemplo"), usa paginas
 * de ejemplo para poder probarlo.
 */
public class HistorialNavegador {

    public static void main(String[] args) {
        Deque<String> historial = new ArrayDeque<>();
        Scanner sc = new Scanner(System.in);
        boolean modoEjemplo = (args.length > 0 && args[0].equalsIgnoreCase("ejemplo"))
                || !sc.hasNextLine();

        if (modoEjemplo) {
            String[] paginas = {
                "www.colegioanahuac.edu.mx",
                "plataformacan.com",
                "www.google.com",
                "es.wikipedia.org",
                "www.youtube.com",
                "github.com"
            };
            for (String pagina : paginas) {
                historial.push(pagina);
            }
            System.out.println("=== HISTORIAL DEL NAVEGADOR (ejemplo) ===");
        } else {
            System.out.println("Escribe las paginas visitadas, una por linea.");
            System.out.println("Termina escribiendo: fin");
            while (true) {
                System.out.print("Pagina visitada: ");
                String pagina = sc.nextLine().trim();
                if (pagina.equalsIgnoreCase("fin")) {
                    break;
                }
                if (!pagina.isEmpty()) {
                    historial.push(pagina);
                }
            }
            System.out.println("\n=== HISTORIAL DEL NAVEGADOR ===");
        }
        sc.close();

        mostrarHistorial(historial);
        simularRegresar(historial, 3);

        System.out.println("\nPagina actual: "
                + (historial.isEmpty() ? "(ninguna)" : historial.peek()));
        System.out.println("Resto de la pila (de la mas reciente a la mas antigua):");
        mostrarHistorial(historial);
    }

    /** La pila se recorre desde la cima: primero la pagina mas reciente. */
    private static void mostrarHistorial(Deque<String> historial) {
        if (historial.isEmpty()) {
            System.out.println("  (historial vacio)");
            return;
        }
        int posicion = 1;
        for (String pagina : historial) {
            System.out.println("  " + posicion + ". " + pagina);
            posicion++;
        }
    }

    /** Simula presionar "regresar" varias veces con pop(). */
    private static void simularRegresar(Deque<String> historial, int veces) {
        for (int i = 1; i <= veces; i++) {
            if (historial.isEmpty()) {
                System.out.println("\nRegresar " + i + ": ya no hay paginas en el historial.");
                return;
            }
            String abandonada = historial.pop();
            String actual = historial.isEmpty() ? "(ninguna)" : historial.peek();
            System.out.println("\nRegresar " + i + ": se abandona " + abandonada);
            System.out.println("  Pagina actual: " + actual);
        }
    }
}
