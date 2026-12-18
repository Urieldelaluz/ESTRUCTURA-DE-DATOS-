public class ColaEnlazada<T> {
    private static class Nodo<T> {
        private final T dato;
        private Nodo<T> siguiente;
        private Nodo(T dato) { this.dato = dato; }
    }

    private Nodo<T> frente;
    private Nodo<T> fin;
    private int tamano;

    public void enqueue(T elemento) {
        Nodo<T> nuevo = new Nodo<>(elemento);
        if (isEmpty()) frente = nuevo;
        else fin.siguiente = nuevo;
        fin = nuevo;
        tamano++;
    }

    public T dequeue() {
        if (isEmpty()) return null;
        T elemento = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        tamano--;
        return elemento;
    }

    public T front() { return isEmpty() ? null : frente.dato; }
    public boolean isEmpty() { return tamano == 0; }
    public int size() { return tamano; }

    public String estado() {
        StringBuilder texto = new StringBuilder("[");
        for (Nodo<T> actual = frente; actual != null; actual = actual.siguiente) {
            if (texto.length() > 1) texto.append(", ");
            texto.append(actual.dato);
        }
        return "frente=" + front() + ", fin=" + (fin == null ? null : fin.dato)
                + ", tamano=" + tamano + ", elementos=" + texto.append("]");
    }
}
