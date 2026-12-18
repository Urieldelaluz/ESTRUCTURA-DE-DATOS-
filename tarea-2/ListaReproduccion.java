import java.util.ArrayList;
import java.util.List;

/**
 * Lista enlazada simple con referencias explicitas a cabeza y cola.
 * Las posiciones se cuentan desde 1. La referencia "actual" marca la
 * cancion en reproduccion para la simulacion.
 */
public class ListaReproduccion {
    private Nodo cabeza;
    private Nodo cola;
    private Nodo actual;
    private int tamanio;

    public boolean estaVacia() { return cabeza == null; }
    public int getTamanio() { return tamanio; }
    public Cancion getActual() { return actual == null ? null : actual.getCancion(); }

    // ---------- Insercion ----------

    /** "Reproducir siguiente": inserta al inicio. Costo O(1). */
    public void insertarAlInicio(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);
        nuevo.setSiguiente(cabeza);
        cabeza = nuevo;
        if (cola == null) {
            cola = nuevo;
            actual = nuevo;
        }
        tamanio++;
    }

    /** "Agregar a la cola": inserta al final usando la referencia cola. Costo O(1). */
    public void insertarAlFinal(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);
        if (cola == null) {
            cabeza = nuevo;
            actual = nuevo;
        } else {
            cola.setSiguiente(nuevo);
        }
        cola = nuevo;
        tamanio++;
    }

    /**
     * Inserta en una posicion (1 = inicio, tamanio + 1 = final),
     * es decir, entre dos nodos. Costo O(n).
     */
    public boolean insertarEnPosicion(Cancion cancion, int posicion) {
        if (posicion < 1 || posicion > tamanio + 1) {
            return false;
        }
        if (posicion == 1) {
            insertarAlInicio(cancion);
            return true;
        }
        if (posicion == tamanio + 1) {
            insertarAlFinal(cancion);
            return true;
        }
        Nodo anterior = nodoEn(posicion - 1);
        Nodo nuevo = new Nodo(cancion);
        nuevo.setSiguiente(anterior.getSiguiente());
        anterior.setSiguiente(nuevo);
        tamanio++;
        return true;
    }

    /** Inserta despues de la cancion con el id indicado. Costo O(n). */
    public boolean insertarDespuesDe(int idBuscado, Cancion cancion) {
        Nodo actualNodo = cabeza;
        while (actualNodo != null && actualNodo.getCancion().getId() != idBuscado) {
            actualNodo = actualNodo.getSiguiente();
        }
        if (actualNodo == null) {
            return false;
        }
        if (actualNodo == cola) {
            insertarAlFinal(cancion);
            return true;
        }
        Nodo nuevo = new Nodo(cancion);
        nuevo.setSiguiente(actualNodo.getSiguiente());
        actualNodo.setSiguiente(nuevo);
        tamanio++;
        return true;
    }

    // ---------- Busqueda ----------

    /** Posiciones (desde 1) de las canciones cuyo titulo coincide. Costo O(n). */
    public List<Integer> buscarPorTitulo(String titulo) {
        return buscar(titulo, true);
    }

    /** Posiciones (desde 1) de las canciones cuyo artista coincide. Costo O(n). */
    public List<Integer> buscarPorArtista(String artista) {
        return buscar(artista, false);
    }

    private List<Integer> buscar(String texto, boolean porTitulo) {
        List<Integer> posiciones = new ArrayList<>();
        Nodo nodo = cabeza;
        int posicion = 1;
        while (nodo != null) {
            String valor = porTitulo ? nodo.getCancion().getTitulo()
                                     : nodo.getCancion().getArtista();
            if (valor.equalsIgnoreCase(texto.trim())) {
                posiciones.add(posicion);
            }
            nodo = nodo.getSiguiente();
            posicion++;
        }
        return posiciones;
    }

    // ---------- Eliminacion ----------

    /** Elimina por id cuidando lista vacia, unico elemento, cabeza y cola. */
    public boolean eliminarPorId(int id) {
        return eliminar(id, null);
    }

    /** Elimina la primera cancion con ese titulo, con los mismos cuidados. */
    public boolean eliminarPorTitulo(String titulo) {
        return eliminar(null, titulo);
    }

    private boolean eliminar(Integer id, String titulo) {
        if (cabeza == null) {
            return false; // lista vacia
        }
        Nodo anterior = null;
        Nodo nodo = cabeza;
        while (nodo != null && !coincide(nodo.getCancion(), id, titulo)) {
            anterior = nodo;
            nodo = nodo.getSiguiente();
        }
        if (nodo == null) {
            return false; // no se encontro
        }
        if (anterior == null) {
            cabeza = nodo.getSiguiente(); // se elimina la cabeza
        } else {
            anterior.setSiguiente(nodo.getSiguiente());
        }
        if (nodo == cola) {
            cola = anterior; // se elimina la cola (null si era el unico)
        }
        if (nodo == actual) {
            actual = nodo.getSiguiente() != null ? nodo.getSiguiente() : cabeza;
        }
        nodo.setSiguiente(null);
        tamanio--;
        return true;
    }

    private boolean coincide(Cancion cancion, Integer id, String titulo) {
        if (id != null) {
            return cancion.getId() == id;
        }
        return cancion.getTitulo().equalsIgnoreCase(titulo.trim());
    }

    // ---------- Simulacion y utilidades ----------

    /**
     * Avanza a la siguiente cancion. Al llegar al final vuelve a la cabeza,
     * como la repeticion de una plataforma de musica. Devuelve la cancion
     * que queda en reproduccion, o null si la lista esta vacia.
     */
    public Cancion avanzarSiguiente() {
        if (cabeza == null) {
            return null;
        }
        if (actual == null || actual.getSiguiente() == null) {
            actual = cabeza;
        } else {
            actual = actual.getSiguiente();
        }
        return actual.getCancion();
    }

    /** Duracion total acumulada de la lista, en segundos. Costo O(n). */
    public int duracionTotalSegundos() {
        int total = 0;
        Nodo nodo = cabeza;
        while (nodo != null) {
            total += nodo.getCancion().getDuracionSegundos();
            nodo = nodo.getSiguiente();
        }
        return total;
    }

    public String duracionTotalFormateada() {
        int total = duracionTotalSegundos();
        return String.format("%d:%02d", total / 60, total % 60);
    }

    private Nodo nodoEn(int posicion) {
        Nodo nodo = cabeza;
        for (int i = 1; i < posicion; i++) {
            nodo = nodo.getSiguiente();
        }
        return nodo;
    }

    /** Recorrido completo con posiciones; marca la cancion en reproduccion. */
    public void mostrar() {
        if (cabeza == null) {
            System.out.println("La lista esta vacia.");
            return;
        }
        Nodo nodo = cabeza;
        int posicion = 1;
        while (nodo != null) {
            String marca = (nodo == actual) ? "  <- reproduciendo" : "";
            System.out.println(posicion + ". " + nodo.getCancion() + marca);
            nodo = nodo.getSiguiente();
            posicion++;
        }
        System.out.println("Canciones: " + tamanio
                + " | Duracion total: " + duracionTotalFormateada());
    }
}
