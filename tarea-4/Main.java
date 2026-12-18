import java.util.Random;
import java.util.function.Supplier;

/** Comparador de ordenación clásica en cuatro escenarios. */
public class Main {
    private static final int N = 1000;
    private static final int REPETICIONES = 20;

    public static void main(String[] args) {
        String[] nombres = {"Ordenado", "Inversamente ordenado",
                "Casi ordenado", "Aleatorio (semilla 42)"};
        int[][] escenarios = {arregloOrdenado(), arregloInverso(),
                arregloCasiOrdenado(), arregloAleatorio()};
        System.out.printf("Comparador de ordenación clásica (n = %d)%n", N);
        for (int e = 0; e < escenarios.length; e++) {
            System.out.printf("%nEscenario: %s%n", nombres[e]);
            System.out.printf("%-24s %14s %14s %12s%n", "Algoritmo",
                    "Comparaciones", "Movimientos", "Tiempo (ms)");
            imprimir(medir(() -> OrdenamientoBurbuja.ordenar(escenarios[e])));
            imprimir(medir(() -> OrdenamientoSeleccion.ordenar(escenarios[e])));
            imprimir(medir(() -> OrdenamientoInsercion.ordenar(escenarios[e])));
        }
    }

    /** Ejecuta, verifica el resultado y promedia el tiempo. */
    private static ResultadoOrdenamiento medir(
            Supplier<ResultadoOrdenamiento> algoritmo) {
        ResultadoOrdenamiento resultado = algoritmo.get();
        verificar(resultado.getArreglo());
        for (int i = 0; i < 5; i++) {
            algoritmo.get(); // calentamiento de la JVM
        }
        long inicio = System.nanoTime();
        for (int i = 0; i < REPETICIONES; i++) {
            algoritmo.get();
        }
        long fin = System.nanoTime();
        resultado.setTiempoMs((fin - inicio) / 1_000_000.0 / REPETICIONES);
        return resultado;
    }

    private static void verificar(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1] > a[i]) {
                throw new IllegalStateException("No quedó ordenado");
            }
        }
    }

    private static void imprimir(ResultadoOrdenamiento r) {
        System.out.printf("%-24s %,14d %,14d %12.3f%n", r.getAlgoritmo(),
                r.getComparaciones(), r.getMovimientos(), r.getTiempoMs());
    }
    // ---------- Escenarios de entrada ----------
    private static int[] arregloOrdenado() {
        int[] a = new int[N];
        for (int i = 0; i < N; i++) {
            a[i] = i + 1;
        }
        return a;
    }

    private static int[] arregloInverso() {
        int[] a = new int[N];
        for (int i = 0; i < N; i++) {
            a[i] = N - i;
        }
        return a;
    }

    /** Ordenado, salvo 10 parejas de vecinos intercambiadas. */
    private static int[] arregloCasiOrdenado() {
        int[] a = arregloOrdenado();
        for (int i = 0; i < N - 1; i += 100) {
            int temp = a[i];
            a[i] = a[i + 1];
            a[i + 1] = temp;
        }
        return a;
    }

    /** Permutación aleatoria reproducible con semilla fija. */
    private static int[] arregloAleatorio() {
        int[] a = arregloOrdenado();
        Random aleatorio = new Random(42);
        for (int i = N - 1; i > 0; i--) {
            int j = aleatorio.nextInt(i + 1);
            int temp = a[i];
            a[i] = a[j];
            a[j] = temp;
        }
        return a;
    }
}
