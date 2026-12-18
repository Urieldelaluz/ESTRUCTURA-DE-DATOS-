import java.util.Arrays;

public class ColaCircular<T> {
    private final Object[] datos;
    private int frente;
    private int fin; // Posicion donde se insertara el siguiente dato.
    private int tamano;

    public ColaCircular(int capacidad) {
        if (capacidad <= 0) throw new IllegalArgumentException(
                "La capacidad debe ser positiva.");
        datos = new Object[capacidad];
    }

    public boolean enqueue(T elemento) {
        if (isFull()) return false;
        datos[fin] = elemento;
        fin = (fin + 1) % datos.length; // Al llegar al final, regresa a 0.
        tamano++;
        return true;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) return null;
        T elemento = (T) datos[frente];
        datos[frente] = null;
        frente = (frente + 1) % datos.length;
        tamano--;
        return elemento;
    }

    @SuppressWarnings("unchecked")
    public T front() { return isEmpty() ? null : (T) datos[frente]; }

    public boolean isEmpty() { return tamano == 0; }
    public boolean isFull() { return tamano == datos.length; }
    public int size() { return tamano; }

    public String estado() {
        return "frente=" + frente + ", fin=" + fin + ", tamano=" + tamano
                + ", arreglo=" + Arrays.toString(datos);
    }
}
