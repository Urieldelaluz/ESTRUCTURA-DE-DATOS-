/**
 * Lista enlazada simple que simula la cola de reproduccion de una
 * plataforma de musica. Mantiene referencias explicitas a la cabeza
 * (primera cancion) y a la cola (ultima cancion), ademas de un puntero
 * a la cancion que se esta reproduciendo.
 */
public class ListaReproduccion {
    private Nodo cabeza;
    private Nodo cola;
    private Nodo actual;
    private int tamano;

    public ListaReproduccion() {
        this.cabeza = null;
        this.cola = null;
        this.actual = null;
        this.tamano = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int getTamano() {
        return tamano;
    }

    /** Inserta al inicio: la cancion sera la siguiente en reproducirse. */
    public void insertarAlInicio(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            actual = nuevo;
        } else {
            nuevo.setSiguiente(cabeza);
            cabeza = nuevo;
        }
        tamano++;
    }

    /** Inserta al final usando la referencia a la cola, sin recorrer. */
    public void insertarAlFinal(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
            actual = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            cola = nuevo;
        }
        tamano++;
    }

    /**
     * Inserta despues de la cancion con el titulo indicado.
     * Devuelve true si la insercion se realizo.
     */
    public boolean insertarDespuesDe(String titulo, Cancion cancion) {
        Nodo aux = cabeza;
        while (aux != null) {
            if (aux.getCancion().getTitulo().equalsIgnoreCase(titulo)) {
                Nodo nuevo = new Nodo(cancion);
                nuevo.setSiguiente(aux.getSiguiente());
                aux.setSiguiente(nuevo);
                if (aux == cola) {
                    cola = nuevo;
                }
                tamano++;
                return true;
            }
            aux = aux.getSiguiente();
        }
        return false;
    }

    /**
     * Busca por titulo o por artista (sin importar mayusculas).
     * Devuelve la posicion empezando en 1, o -1 si no se encuentra.
     */
    public int buscar(String texto) {
        Nodo aux = cabeza;
        int posicion = 1;
        while (aux != null) {
            Cancion c = aux.getCancion();
            if (c.getTitulo().equalsIgnoreCase(texto)
                    || c.getArtista().equalsIgnoreCase(texto)) {
                return posicion;
            }
            aux = aux.getSiguiente();
            posicion++;
        }
        return -1;
    }

    /** Elimina por id. Cuida lista vacia, unico elemento, cabeza y cola. */
    public boolean eliminarPorId(int id) {
        if (estaVacia()) {
            return false;
        }
        if (cabeza.getCancion().getId() == id) {
            return eliminarCabeza();
        }
        Nodo anterior = cabeza;
        Nodo aux = cabeza.getSiguiente();
        while (aux != null) {
            if (aux.getCancion().getId() == id) {
                anterior.setSiguiente(aux.getSiguiente());
                if (aux == cola) {
                    cola = anterior;
                }
                if (aux == actual) {
                    actual = aux.getSiguiente();
                }
                tamano--;
                return true;
            }
            anterior = aux;
            aux = aux.getSiguiente();
        }
        return false;
    }

    /** Elimina por titulo, con los mismos cuidados de casos borde. */
    public boolean eliminarPorTitulo(String titulo) {
        if (estaVacia()) {
            return false;
        }
        if (cabeza.getCancion().getTitulo().equalsIgnoreCase(titulo)) {
            return eliminarCabeza();
        }
        Nodo anterior = cabeza;
        Nodo aux = cabeza.getSiguiente();
        while (aux != null) {
            if (aux.getCancion().getTitulo().equalsIgnoreCase(titulo)) {
                anterior.setSiguiente(aux.getSiguiente());
                if (aux == cola) {
                    cola = anterior;
                }
                if (aux == actual) {
                    actual = aux.getSiguiente();
                }
                tamano--;
                return true;
            }
            anterior = aux;
            aux = aux.getSiguiente();
        }
        return false;
    }

    private boolean eliminarCabeza() {
        Nodo eliminada = cabeza;
        cabeza = cabeza.getSiguiente();
        if (cabeza == null) { // era el unico elemento
            cola = null;
        }
        if (actual == eliminada) {
            actual = cabeza;
        }
        tamano--;
        return true;
    }

    /** Avanza a la siguiente cancion y la devuelve (null si ya no hay). */
    public Cancion siguienteCancion() {
        if (actual == null) {
            return null;
        }
        actual = actual.getSiguiente();
        return actual == null ? null : actual.getCancion();
    }

    public Cancion cancionActual() {
        return actual == null ? null : actual.getCancion();
    }

    /** Suma la duracion de todas las canciones, en segundos. */
    public int duracionTotalSegundos() {
        int total = 0;
        Nodo aux = cabeza;
        while (aux != null) {
            total += aux.getCancion().getDuracionSegundos();
            aux = aux.getSiguiente();
        }
        return total;
    }

    public String duracionTotalFormateada() {
        int total = duracionTotalSegundos();
        return String.format("%d:%02d", total / 60, total % 60);
    }

    /** Muestra la lista completa, marcando la cancion actual con ->. */
    public void mostrar() {
        if (estaVacia()) {
            System.out.println("La lista de reproduccion esta vacia.");
            return;
        }
        Nodo aux = cabeza;
        int posicion = 1;
        while (aux != null) {
            String marca = (aux == actual) ? " -> " : "    ";
            System.out.println(marca + posicion + ". " + aux.getCancion());
            aux = aux.getSiguiente();
            posicion++;
        }
        System.out.println("Total: " + tamano + " canciones, "
                + duracionTotalFormateada() + " de musica.");
    }
}
