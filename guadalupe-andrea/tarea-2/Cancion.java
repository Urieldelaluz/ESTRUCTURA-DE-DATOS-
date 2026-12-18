/**
 * Cancion que se guarda dentro de cada nodo de la lista de reproduccion.
 * Tarea 2 de Estructura de Datos - Martinez Zuniga Guadalupe Andrea.
 */
public class Cancion {
    private final int id;
    private final String titulo;
    private final String artista;
    private final int duracionSegundos;

    public Cancion(int id, String titulo, String artista, int duracionSegundos) {
        this.id = id;
        this.titulo = titulo;
        this.artista = artista;
        this.duracionSegundos = duracionSegundos;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getArtista() {
        return artista;
    }

    public int getDuracionSegundos() {
        return duracionSegundos;
    }

    /** Devuelve la duracion con formato minutos:segundos, por ejemplo 3:45. */
    public String duracionFormateada() {
        return String.format("%d:%02d", duracionSegundos / 60, duracionSegundos % 60);
    }

    @Override
    public String toString() {
        return "[" + id + "] " + titulo + " - " + artista
                + " (" + duracionFormateada() + ")";
    }
}
