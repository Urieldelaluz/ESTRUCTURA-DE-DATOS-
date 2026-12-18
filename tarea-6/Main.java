public class Main {
    public static void main(String[] args) {
        demostrarColaLineal();
        demostrarColaCircular();
        demostrarColaEnlazada();
        demostrarDeque();
    }

    private static void demostrarColaLineal() {
        System.out.println("=== 1. COLA LINEAL CON ARREGLO (capacidad 5) ===");
        ColaLineal<String> cola = new ColaLineal<>(5);
        for (String trabajo : new String[]{"A", "B", "C", "D", "E"}) {
            System.out.println("enqueue(" + trabajo + ") -> " + cola.enqueue(trabajo));
        }
        System.out.println("Estado inicial: " + cola.estado());
        System.out.println("dequeue() -> " + cola.dequeue());
        System.out.println("dequeue() -> " + cola.dequeue());
        System.out.println("Estado tras atender A y B: " + cola.estado());
        System.out.println("enqueue(F) -> " + cola.enqueue("F")
                + " (se rechaza aunque las posiciones 0 y 1 estan libres)");
        System.out.println("front() -> " + cola.front());
        System.out.println("isEmpty() -> " + cola.isEmpty() + "\n");
    }

    private static void demostrarColaCircular() {
        System.out.println("=== 2. COLA CIRCULAR CON ARREGLO (capacidad 5) ===");
        ColaCircular<String> cola = new ColaCircular<>(5);
        for (String trabajo : new String[]{"A", "B", "C", "D", "E"}) cola.enqueue(trabajo);
        System.out.println("Estado inicial: " + cola.estado());
        System.out.println("dequeue() -> " + cola.dequeue());
        System.out.println("dequeue() -> " + cola.dequeue());
        System.out.println("enqueue(F) -> " + cola.enqueue("F")
                + " (reutiliza la posicion 0)");
        System.out.println("enqueue(G) -> " + cola.enqueue("G")
                + " (reutiliza la posicion 1)");
        System.out.println("Estado con la vuelta completa: " + cola.estado());
        System.out.println("dequeue() -> " + cola.dequeue());
        System.out.println("enqueue(H) -> " + cola.enqueue("H")
                + " (reutiliza la posicion 2)");
        System.out.println("Estado final: " + cola.estado());
        System.out.println("Orden logico de atencion: D, E, F, G, H");
        System.out.println("front() -> " + cola.front() + "\n");
    }

    private static void demostrarColaEnlazada() {
        System.out.println("=== 3. COLA CON LISTA ENLAZADA ===");
        ColaEnlazada<String> cola = new ColaEnlazada<>();
        cola.enqueue("Reporte"); cola.enqueue("Factura");
        cola.enqueue("Presentacion"); cola.enqueue("Contrato");
        System.out.println("Estado inicial: " + cola.estado());
        System.out.println("dequeue() -> " + cola.dequeue());
        cola.enqueue("Nomina");
        System.out.println("Estado tras atender Reporte y agregar Nomina: " + cola.estado());
        System.out.println("front() -> " + cola.front());
        System.out.println("isEmpty() -> " + cola.isEmpty() + "\n");
    }

    private static void demostrarDeque() {
        System.out.println("=== 4. DEQUE: URGENTES AL FRENTE ===");
        DequeEnlazada<String> deque = new DequeEnlazada<>();
        deque.addRear("Tarea normal 1");
        deque.addRear("Tarea normal 2");
        deque.addRear("Tarea normal 3");
        System.out.println("Estado inicial: " + deque.estado());
        deque.addFront("URGENTE: examen");
        System.out.println("addFront(URGENTE: examen): " + deque.estado());
        System.out.println("removeFront() -> " + deque.removeFront());
        System.out.println("removeRear() -> " + deque.removeRear()
                + " (se retira la ultima tarea normal)");
        deque.addFront("URGENTE: constancia");
        System.out.println("Estado final: " + deque.estado());
        System.out.println("peekFront() -> " + deque.peekFront());
        System.out.println("peekRear() -> " + deque.peekRear());
    }
}
