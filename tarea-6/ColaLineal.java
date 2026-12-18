import java.util.Arrays;

public class ColaLineal<T> {
    private final Object[] datos;
    private int frente;
    private int fin; // Primera posicion libre despues del ultimo dato.

    public ColaLineal(int capacidad) {
        if (capacidad <= 0) throw new IllegalArgumentException(
                "La capacidad debe ser positiva.");
        datos = new Object[capacidad];
    }

    public boolean enqueue(T elemento) {
        if (fin == datos.length) return false;
        // No reutiliza las posiciones anteriores a frente: ahi esta el desperdicio.
        datos[fin++] = elemento;
        return true;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) return null;
        T elemento = (T) datos[frente];
        datos[frente++] = null;
        return elemento;
    }

    @SuppressWarnings("unchecked")
    public T front() { return isEmpty() ? null : (T) datos[frente]; }

    public boolean isEmpty() { return frente == fin; }
    public int size() { return fin - frente; }

    public String estado() {
        return "frente=" + frente + ", fin=" + fin + ", tamano=" + size()
                + ", arreglo=" + Arrays.toString(datos);
    }
}
