/** Arreglo ordenado y contadores de una ejecución. */
public class ResultadoOrdenamiento {
    private final String algoritmo;
    private final int[] arreglo;
    private final long comparaciones;
    private final long movimientos;
    private double tiempoMs;

    public ResultadoOrdenamiento(String algoritmo, int[] arreglo,
                                 long comparaciones, long movimientos) {
        this.algoritmo = algoritmo;
        this.arreglo = arreglo;
        this.comparaciones = comparaciones;
        this.movimientos = movimientos;
    }

    public String getAlgoritmo()   { return algoritmo; }
    public int[] getArreglo()      { return arreglo; }
    public long getComparaciones() { return comparaciones; }
    public long getMovimientos()   { return movimientos; }
    public double getTiempoMs()    { return tiempoMs; }
    public void setTiempoMs(double tiempoMs) { this.tiempoMs = tiempoMs; }
}
