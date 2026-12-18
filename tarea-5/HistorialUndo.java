/** Editor minimo cuyo historial de estados anteriores vive en una pila enlazada. */
public class HistorialUndo {
    private final PilaEnlazada<String> historial = new PilaEnlazada<>();
    private String texto = "";

    public String texto() {
        return texto;
    }

    /** Registra el estado anterior antes de aplicar la modificacion. */
    public void escribir(String nuevoTexto) {
        historial.push(texto);
        texto = nuevoTexto;
    }

    public void agregar(String fragmento) {
        escribir(texto + fragmento);
    }

    /** Deshace un paso; devuelve false si ya no hay historial. */
    public boolean deshacer() {
        if (historial.isEmpty()) return false;
        texto = historial.pop();
        return true;
    }

    public int pasosDisponibles() {
        return historial.size();
    }
}
