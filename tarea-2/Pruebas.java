import java.util.List;

/** Casos de prueba documentados de la Tarea 2. */
public class Pruebas {
    private static int pasadas = 0;
    private static int total = 0;

    private static void verificar(String caso, boolean condicion) {
        total++;
        if (condicion) pasadas++;
        System.out.println((condicion ? "OK   " : "FALLO") + " | " + caso);
    }

    public static void main(String[] args) {
        ListaReproduccion lista = new ListaReproduccion();

        // Casos borde con lista vacia
        verificar("Eliminar en lista vacia devuelve false", !lista.eliminarPorId(1));
        verificar("Avanzar en lista vacia devuelve null", lista.avanzarSiguiente() == null);
        verificar("Duracion de lista vacia es 0", lista.duracionTotalSegundos() == 0);

        // Inserciones
        lista.insertarAlFinal(new Cancion(1, "Imagine", "John Lennon", 187));
        lista.insertarAlFinal(new Cancion(2, "Hotel California", "Eagles", 390));
        lista.insertarAlInicio(new Cancion(3, "Bohemian Rhapsody", "Queen", 355));
        verificar("Inicio + final dejan 3 canciones", lista.getTamanio() == 3);
        verificar("La cabeza es la insertada al inicio",
                lista.buscarPorTitulo("Bohemian Rhapsody").equals(List.of(1)));
        verificar("Insertar en posicion 2 (entre nodos)",
                lista.insertarEnPosicion(new Cancion(4, "Yesterday", "The Beatles", 125), 2));
        verificar("Insertar despues del id 2",
                lista.insertarDespuesDe(2, new Cancion(5, "Imagine", "John Lennon", 187)));
        verificar("Posicion invalida se rechaza",
                !lista.insertarEnPosicion(new Cancion(6, "X", "Y", 10), 99));
        verificar("Id inexistente se rechaza",
                !lista.insertarDespuesDe(99, new Cancion(6, "X", "Y", 10)));

        // Busquedas
        verificar("Buscar titulo repetido da dos posiciones",
                lista.buscarPorTitulo("imagine").equals(List.of(3, 5)));
        verificar("Buscar por artista",
                lista.buscarPorArtista("Queen").equals(List.of(1)));
        verificar("Buscar sin resultados da lista vacia",
                lista.buscarPorTitulo("No existe").isEmpty());

        // Duracion y simulacion
        verificar("Duracion total 355+125+187+390+187 = 1244 s",
                lista.duracionTotalSegundos() == 1244);
        // La que suena es Imagine (la primera insertada); la siguiente es Hotel California.
        verificar("Avanzar pasa de Imagine a Hotel California",
                lista.avanzarSiguiente().getTitulo().equals("Hotel California"));

        // Eliminaciones: cabeza, cola, intermedio, inexistente
        verificar("Eliminar la cabeza por titulo", lista.eliminarPorTitulo("Bohemian Rhapsody"));
        verificar("Nueva cabeza es Yesterday",
                lista.buscarPorTitulo("Yesterday").equals(List.of(1)));
        verificar("Eliminar la cola por id", lista.eliminarPorId(5));
        lista.insertarAlFinal(new Cancion(7, "Final", "Artista", 60));
        verificar("Tras eliminar la cola, agregar al final funciona",
                lista.buscarPorTitulo("Final").equals(List.of(4)));
        verificar("Eliminar inexistente devuelve false", !lista.eliminarPorId(99));

        // Hasta dejarla vacia: unico elemento
        lista.eliminarPorId(4);
        lista.eliminarPorId(1);
        lista.eliminarPorId(2);
        verificar("Queda un unico elemento", lista.getTamanio() == 1);
        verificar("Eliminar el unico elemento", lista.eliminarPorId(7));
        verificar("La lista queda vacia y reutilizable",
                lista.estaVacia() && lista.getTamanio() == 0);
        lista.insertarAlFinal(new Cancion(8, "Nueva", "Artista", 100));
        verificar("Se puede volver a insertar tras vaciar",
                lista.buscarPorTitulo("Nueva").equals(List.of(1)));

        System.out.println();
        lista.mostrar();
        System.out.println();
        System.out.println("Pruebas pasadas: " + pasadas + " de " + total);
        if (pasadas != total) System.exit(1);
    }
}
