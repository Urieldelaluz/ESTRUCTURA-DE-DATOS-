public class DequeEnlazada<T> {
    private static class Nodo<T> {
        private final T dato;
        private Nodo<T> anterior;
        private Nodo<T> siguiente;
        private Nodo(T dato) { this.dato = dato; }
    }

    private Nodo<T> frente;
    private Nodo<T> fin;
    private int tamano;

    public void addRear(T elemento) {
        Nodo<T> nuevo = new Nodo<>(elemento);
        if (isEmpty()) frente = nuevo;
        else { nuevo.anterior = fin; fin.siguiente = nuevo; }
        fin = nuevo;
        tamano++;
    }

    public void addFront(T elemento) {
        Nodo<T> nuevo = new Nodo<>(elemento);
        if (isEmpty()) fin = nuevo;
        else { nuevo.siguiente = frente; frente.anterior = nuevo; }
        frente = nuevo;
        tamano++;
    }

    public T removeFront() {
        if (isEmpty()) return null;
        T elemento = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        else frente.anterior = null;
        tamano--;
        return elemento;
    }

    public T removeRear() {
        if (isEmpty()) return null;
        T elemento = fin.dato;
        fin = fin.anterior;
        if (fin == null) frente = null;
        else fin.siguiente = null;
        tamano--;
        return elemento;
    }

    public T peekFront() { return isEmpty() ? null : frente.dato; }
    public T peekRear() { return isEmpty() ? null : fin.dato; }
    public boolean isEmpty() { return tamano == 0; }
    public int size() { return tamano; }

    public String estado() {
        StringBuilder texto = new StringBuilder("[");
        for (Nodo<T> actual = frente; actual != null; actual = actual.siguiente) {
            if (texto.length() > 1) texto.append(", ");
            texto.append(actual.dato);
        }
        return "frente=" + peekFront() + ", fin=" + peekRear()
                + ", tamano=" + tamano + ", elementos=" + texto.append("]");
    }
}
