// Clase padre: concentra los datos y comportamientos comunes
// de todas las personas de la institución.
public class Persona {

    // Atributo privado: solo se accede a él con getter y setter.
    private String nombre;

    // Atributo protegido: las clases hijas pueden usarlo directamente.
    protected int edad;

    // Atributo público: puede leerse desde cualquier clase.
    public String institucion;

    // Otro atributo privado para reforzar el encapsulamiento.
    private String correo;

    // Constructor de la clase padre. Las hijas lo invocan con super(...).
    public Persona(String nombre, int edad, String institucion, String correo) {
        this.nombre = nombre;
        this.edad = edad;
        this.institucion = institucion;
        this.correo = correo;
    }

    // Método pensado para ser reinterpretado (sobrescrito)
    // por cada clase hija: base del polimorfismo.
    public void realizarActividad() {
        System.out.println(nombre + " participa en la institución.");
    }

    // Muestra los datos generales heredados por las tres hijas.
    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Institución: " + institucion);
        System.out.println("Correo: " + correo);
    }

    // Getters y setters: acceso controlado a los atributos privados.
    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }

    public void setEdad(int edad) {
        if (edad > 0) { // Validación sencilla antes de asignar.
            this.edad = edad;
        }
    }

    public String getCorreo() { return correo; }

    public void setCorreo(String correo) { this.correo = correo; }
}
