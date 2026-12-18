import java.util.Arrays;

/** Selección: busca el menor de la parte no ordenada en cada pasada. */
public class OrdenamientoSeleccion {
    public static ResultadoOrdenamiento ordenar(int[] original) {
        int[] a = Arrays.copyOf(original, original.length);
        long comparaciones = 0;
        long intercambios = 0;
        for (int i = 0; i < a.length - 1; i++) {
            int indiceMenor = i;
            for (int j = i + 1; j < a.length; j++) {
                comparaciones++;
                if (a[j] < a[indiceMenor]) {
                    indiceMenor = j;
                }
            }
            if (indiceMenor != i) {
                int temp = a[i];
                a[i] = a[indiceMenor];
                a[indiceMenor] = temp;
                intercambios++;
            }
        }
        return new ResultadoOrdenamiento("Selección", a,
                comparaciones, intercambios);
    }
}
