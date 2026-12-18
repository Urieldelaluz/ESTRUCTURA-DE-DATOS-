import java.util.HashMap;
import java.util.LinkedList;

// Clase hija: hereda de Persona con la palabra extends.
public class Profesor extends Persona {

    // Atributo propio privado (encapsulamiento).
    private String especialidad;

    // LinkedList: lista enlazada; guarda los grupos del profesor
    // en el orden en que se agregan.
    private LinkedList<String> grupos;

    // HashMap: pares clave-valor; relaciona cada grupo
    // con su horario de clase.
    private HashMap<String, String> horarios;

    // Constructor: datos comunes al padre con super(...)
    // e inicialización de atributos y colecciones propias.
    public Profesor(String nombre, int edad, String institucion,
                    String correo, String especialidad) {
        super(nombre, edad, institucion, correo);
        this.especialidad = especialidad;
        this.grupos = new LinkedList<>();
        this.horarios = new HashMap<>();
    }

    // Agrega un grupo al final de la lista enlazada.
    public void agregarGrupo(String grupo) {
        grupos.add(grupo);
    }

    // Registra el horario de un grupo en el mapa.
    public void asignarHorario(String grupo, String horario) {
        horarios.put(grupo, horario);
    }

    // Reinterpretación del método del padre (polimorfismo).
    @Override
    public void realizarActividad() {
        System.out.println(getNombre() + " imparte " + especialidad
                + " en los grupos " + grupos + ".");
    }

    // Getters y setters de los atributos propios.
    public String getEspecialidad() { return especialidad; }

    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public LinkedList<String> getGrupos() { return grupos; }

    public HashMap<String, String> getHorarios() { return horarios; }
}
