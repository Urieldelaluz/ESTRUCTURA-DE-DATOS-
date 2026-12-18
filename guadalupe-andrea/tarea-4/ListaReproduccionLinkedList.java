import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/**
 * Tarea 4 de Estructura de Datos: lista de reproduccion con LinkedList.
 * Alumna: Martinez Zuniga Guadalupe Andrea - Matricula: BJ26620319
 */
public class ListaReproduccionLinkedList {

    public static void main(String[] args) {
        LinkedList<Cancion> lista = new LinkedList<>();
        lista.add(new Cancion("Amanecer", "Luna Rivera"));
        lista.add(new Cancion("Ruta 66", "Los Caminantes"));
        lista.add(new Cancion("Mar Abierto", "Sofia Mar"));
        lista.add(new Cancion("Neon y Polvo", "DJ Prisma"));
        lista.add(new Cancion("Casa de Papel", "Trio Andante"));

        System.out.println("=== LISTA DE REPRODUCCION INICIAL ===");
        mostrar(lista);

        lista.addFirst(new Cancion("Intro Solar", "Luna Rivera"));
        lista.addLast(new Cancion("Ultimo Tren", "Trio Andante"));
        System.out.println("\n=== DESPUES DE AGREGAR AL INICIO Y AL FINAL ===");
        mostrar(lista);

        String aEliminar = "Neon y Polvo";
        boolean eliminada = eliminarPorNombre(lista, aEliminar);
        System.out.println("\nSe elimino '" + aEliminar + "': " + eliminada);

        System.out.println("\n=== SIMULACION DE REPRODUCCION ===");
        reproducir(lista);

        System.out.println("\n=== LISTA FINAL ===");
        mostrar(lista);
    }

    private static void mostrar(LinkedList<Cancion> lista) {
        int posicion = 1;
        for (Cancion cancion : lista) {
            System.out.println(posicion + ". " + cancion);
            posicion++;
        }
        System.out.println("Total de canciones: " + lista.size());
    }

    /** Elimina la primera cancion cuyo titulo coincide con el nombre. */
    private static boolean eliminarPorNombre(LinkedList<Cancion> lista, String nombre) {
        Iterator<Cancion> it = lista.iterator();
        while (it.hasNext()) {
            if (it.next().getTitulo().equalsIgnoreCase(nombre)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    /** Recorre la lista como si cada cancion sonara y pasara a la siguiente. */
    private static void reproducir(LinkedList<Cancion> lista) {
        ListIterator<Cancion> it = lista.listIterator();
        while (it.hasNext()) {
            Cancion actual = it.next();
            System.out.println("Reproduciendo: " + actual);
            if (it.hasNext()) {
                System.out.println("  -> Siguiente en la lista...");
            } else {
                System.out.println("  -> Fin de la lista de reproduccion.");
            }
        }
    }
}
