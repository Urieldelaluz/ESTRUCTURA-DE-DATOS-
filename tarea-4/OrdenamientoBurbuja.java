import java.util.Arrays;

/** Intercambio (burbuja) con detección de pasada sin intercambios. */
public class OrdenamientoBurbuja {
    public static ResultadoOrdenamiento ordenar(int[] original) {
        int[] a = Arrays.copyOf(original, original.length);
        long comparaciones = 0;
        long intercambios = 0;
        for (int i = 0; i < a.length - 1; i++) {
            boolean huboIntercambio = false;
            for (int j = 0; j < a.length - 1 - i; j++) {
                comparaciones++;
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    intercambios++;
                    huboIntercambio = true;
                }
            }
            if (!huboIntercambio) {
                break; // ya está ordenado
            }
        }
        return new ResultadoOrdenamiento("Intercambio (burbuja)", a,
                comparaciones, intercambios);
    }
}
