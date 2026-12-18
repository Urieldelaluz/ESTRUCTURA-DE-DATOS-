import java.util.ArrayList;

// Clase hija: hereda de Persona con la palabra extends.
public class Estudiante extends Persona {

    // Atributos propios del estudiante (privados: encapsulamiento).
    private String matricula;
    private double promedio;

    // ArrayList: lista ordenada que crece dinámicamente;
    // aquí guarda las materias que cursa el estudiante.
    private ArrayList<String> materias;

    // Constructor: envía los datos comunes al padre con super(...)
    // e inicializa los atributos propios.
    public Estudiante(String nombre, int edad, String institucion,
                      String correo, String matricula, double promedio) {
        super(nombre, edad, institucion, correo);
        this.matricula = matricula;
        this.promedio = promedio;
        this.materias = new ArrayList<>();
    }

    // Agrega una materia a la lista.
    public void agregarMateria(String materia) {
        materias.add(materia);
    }

    // Reinterpretación del método del padre (polimorfismo):
    // el estudiante realiza su propia actividad.
    @Override
    public void realizarActividad() {
        System.out.println(getNombre() + " estudia " + materias.size()
                + " materias y su promedio es " + promedio + ".");
    }

    // Getters y setters de los atributos propios.
    public String getMatricula() { return matricula; }

    public void setMatricula(String matricula) { this.matricula = matricula; }

    public double getPromedio() { return promedio; }

    public void setPromedio(double promedio) {
        if (promedio >= 0 && promedio <= 10) {
            this.promedio = promedio;
        }
    }

    public ArrayList<String> getMaterias() { return materias; }
}
