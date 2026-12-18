import java.util.Arrays;

/** Inserción: inserta cada clave en la parte ya ordenada. */
public class OrdenamientoInsercion {
    public static ResultadoOrdenamiento ordenar(int[] original) {
        int[] a = Arrays.copyOf(original, original.length);
        long comparaciones = 0;
        long desplazamientos = 0;
        for (int i = 1; i < a.length; i++) {
            int clave = a[i];
            int j = i - 1;
            while (j >= 0) {
                comparaciones++;
                if (a[j] > clave) {
                    a[j + 1] = a[j];
                    desplazamientos++;
                    j--;
                } else {
                    break;
                }
            }
            a[j + 1] = clave;
        }
        return new ResultadoOrdenamiento("Inserción", a,
                comparaciones, desplazamientos);
    }
}
