import java.util.EmptyStackException;

/** Pila respaldada por un arreglo que duplica su capacidad al llenarse. */
public class PilaVector<T> implements Pila<T> {
    private Object[] datos;
    private int tamano;

    public PilaVector() {
        this(8);
    }

    public PilaVector(int capacidadInicial) {
        if (capacidadInicial < 1) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
        }
        datos = new Object[capacidadInicial];
    }

    @Override
    public void push(T elemento) {
        if (tamano == datos.length) {
            Object[] nuevo = new Object[datos.length * 2];
            System.arraycopy(datos, 0, nuevo, 0, tamano);
            datos = nuevo;
        }
        datos[tamano++] = elemento;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) throw new EmptyStackException();
        T elemento = (T) datos[--tamano];
        datos[tamano] = null; // evita retener referencias innecesarias
        return elemento;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) throw new EmptyStackException();
        return (T) datos[tamano - 1];
    }

    @Override public boolean isEmpty() { return tamano == 0; }
    @Override public int size() { return tamano; }
    public int capacidad() { return datos.length; }
}
