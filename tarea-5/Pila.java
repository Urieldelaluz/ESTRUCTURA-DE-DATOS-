import java.util.EmptyStackException;

/** Contrato comun de una pila LIFO (ultimo en entrar, primero en salir). */
public interface Pila<T> {
    void push(T elemento);
    T pop() throws EmptyStackException;
    T peek() throws EmptyStackException;
    boolean isEmpty();
    int size();

    default T top() {
        return peek();
    }
}
