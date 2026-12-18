import java.util.EmptyStackException;

/** Pila de nodos enlazados; crece elemento por elemento, sin capacidad fija. */
public class PilaEnlazada<T> implements Pila<T> {
    private static class Nodo<T> {
        final T dato;
        final Nodo<T> siguiente;

        Nodo(T dato, Nodo<T> siguiente) {
            this.dato = dato;
            this.siguiente = siguiente;
        }
    }

    private Nodo<T> cima;
    private int tamano;

    @Override
    public void push(T elemento) {
        cima = new Nodo<>(elemento, cima);
        tamano++;
    }

    @Override
    public T pop() {
        if (isEmpty()) throw new EmptyStackException();
        T elemento = cima.dato;
        cima = cima.siguiente;
        tamano--;
        return elemento;
    }

    @Override
    public T peek() {
        if (isEmpty()) throw new EmptyStackException();
        return cima.dato;
    }

    @Override public boolean isEmpty() { return tamano == 0; }
    @Override public int size() { return tamano; }
}
