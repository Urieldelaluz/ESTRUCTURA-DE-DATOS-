import java.util.HashSet;

// Clase hija: hereda de Persona con la palabra extends.
public class EmpleadoAdministrativo extends Persona {

    // Atributo propio privado (encapsulamiento).
    private String departamento;

    // HashSet: conjunto sin elementos repetidos;
    // guarda los permisos del empleado en el sistema.
    private HashSet<String> permisos;

    // Constructor: datos comunes al padre con super(...)
    // e inicialización de atributos y colección propios.
    public EmpleadoAdministrativo(String nombre, int edad, String institucion,
                                  String correo, String departamento) {
        super(nombre, edad, institucion, correo);
        this.departamento = departamento;
        this.permisos = new HashSet<>();
    }

    // Agrega un permiso; si ya existe, el conjunto no lo duplica.
    public void agregarPermiso(String permiso) {
        permisos.add(permiso);
    }

    // Reinterpretación del método del padre (polimorfismo).
    @Override
    public void realizarActividad() {
        System.out.println(getNombre() + " trabaja en " + departamento
                + " con permisos " + permisos + ".");
    }

    // Getters y setters de los atributos propios.
    public String getDepartamento() { return departamento; }

    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public HashSet<String> getPermisos() { return permisos; }
}
