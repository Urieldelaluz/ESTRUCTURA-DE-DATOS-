import java.util.EmptyStackException;

/** Demostracion y pruebas de la Tarea 5. */
public class Main {
    private static int pasadas = 0;
    private static int total = 0;

    private static void verificar(String nombre, boolean condicion) {
        total++;
        if (condicion) pasadas++;
        System.out.println((condicion ? "[OK]    " : "[FALLO] ") + nombre);
    }

    private static void verificarError(String nombre, Runnable accion) {
        boolean lanzo = false;
        try {
            accion.run();
        } catch (IllegalArgumentException | ArithmeticException
                 | EmptyStackException e) {
            lanzo = true;
            System.out.println("        -> " + e.getClass().getSimpleName()
                    + ": " + e.getMessage());
        }
        verificar(nombre, lanzo);
    }

    private static boolean cerca(double a, double b) {
        return Math.abs(a - b) < 1e-9;
    }

    public static void main(String[] args) {
        System.out.println("=== Expresiones: infija -> postfija -> resultado ===");
        String[][] casos = {
            {"3 + 4 * 2", "3 4 2 * +", "11"},
            {"(3 + 4) * 2", "3 4 + 2 *", "14"},
            {"2 ^ 3 ^ 2", "2 3 2 ^ ^", "512"},
            {"10 - 4 - 3", "10 4 - 3 -", "3"},
            {"[2 + {3 * (4 - 1)}] / 11", "2 3 4 1 - * + 11 /", "1"},
            {"-5 + 3", "5 u- 3 +", "-2"},
            {"2 ^ -2", "2 2 u- ^", "0.25"},
            {"7.5 / 2.5 + 1", "7.5 2.5 / 1 +", "4"},
        };
        for (String[] caso : casos) {
            String postfija = EvaluadorExpresiones.infijaAPostfija(caso[0]);
            double resultado = EvaluadorExpresiones.evaluarPostfija(postfija);
            System.out.printf("%-28s -> %-22s = %s%n",
                    caso[0], postfija, resultado);
            verificar("postfija y valor de " + caso[0],
                    postfija.equals(caso[1])
                            && cerca(resultado, Double.parseDouble(caso[2])));
        }

        System.out.println("\n=== Casos borde ===");
        verificar("balanceo correcto",
                EvaluadorExpresiones.balanceada("{[()]}"));
        verificar("balanceo incorrecto detectado",
                !EvaluadorExpresiones.balanceada("([)]"));
        verificarError("expresion mal formada: 3 + * 2",
                () -> EvaluadorExpresiones.evaluar("3 + * 2"));
        verificarError("parentesis sin cerrar: (3 + 4",
                () -> EvaluadorExpresiones.evaluar("(3 + 4"));
        verificarError("division entre cero: 5 / 0",
                () -> EvaluadorExpresiones.evaluar("5 / 0"));
        verificarError("token invalido: 3 & 4",
                () -> EvaluadorExpresiones.evaluar("3 & 4"));
        verificarError("pop en pila vacia",
                () -> new PilaEnlazada<Integer>().pop());
        verificarError("peek en pila vacia",
                () -> new PilaVector<Integer>().peek());

        System.out.println("\n=== Pila con vector: redimensionamiento ===");
        PilaVector<Integer> vector = new PilaVector<>(2);
        for (int i = 1; i <= 5; i++) vector.push(i);
        System.out.println("capacidad tras 5 push (inicial 2): "
                + vector.capacidad() + ", cima: " + vector.peek());
        verificar("el vector crecio y conserva el orden LIFO",
                vector.capacidad() == 8 && vector.pop() == 5
                        && vector.pop() == 4 && vector.size() == 3);

        System.out.println("\n=== Historial Undo (pila enlazada) ===");
        HistorialUndo editor = new HistorialUndo();
        editor.escribir("Hola");
        editor.agregar(" mundo");
        editor.agregar("!");
        System.out.println("texto: \"" + editor.texto() + "\"");
        editor.deshacer();
        System.out.println("deshacer -> \"" + editor.texto() + "\"");
        editor.deshacer();
        System.out.println("deshacer -> \"" + editor.texto() + "\"");
        editor.deshacer();
        System.out.println("deshacer -> \"" + editor.texto() + "\"");
        verificar("Undo agota el historial sin error",
                editor.texto().isEmpty() && !editor.deshacer());

        System.out.printf("%nPruebas: %d/%d correctas%n", pasadas, total);
        if (pasadas != total) System.exit(1);
    }
}
