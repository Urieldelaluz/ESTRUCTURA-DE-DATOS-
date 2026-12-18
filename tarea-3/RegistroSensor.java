import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Modela una lectura de un sensor ambiental.
 * Combina tipos primitivos con atributos de tipo objeto (String).
 */
public class RegistroSensor {
    private int id;              // Identificador entero del sensor
    private double temperatura;  // Grados Celsius, con decimales
    private double humedad;      // Porcentaje de humedad relativa
    private boolean activo;      // true si el sensor esta en operacion
    private char calidad;        // 'A' alta, 'B' media, 'C' baja
    private String ubicacion;    // Lugar donde esta instalado
    private String marcaTiempo;  // Fecha y hora de la lectura

    public RegistroSensor(int id, double temperatura, double humedad,
                          boolean activo, char calidad,
                          String ubicacion, String marcaTiempo) {
        this.id = id;
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.activo = activo;
        this.calidad = calidad;
        this.ubicacion = ubicacion;
        this.marcaTiempo = marcaTiempo;
    }

    /**
     * Valida el registro contra las reglas del sistema.
     * Entrada: los atributos del objeto.
     * Salida: "Valido" o la descripcion del primer error encontrado.
     */
    public String validar() {
        if (id <= 0) {
            return "Invalido: el id debe ser mayor que 0";
        }
        if (Double.isNaN(temperatura) || temperatura < -40 || temperatura > 60) {
            return "Invalido: temperatura fuera de rango (-40 a 60 C)";
        }
        if (Double.isNaN(humedad) || humedad < 0 || humedad > 100) {
            return "Invalido: humedad fuera de rango (0 a 100 %)";
        }
        if (calidad != 'A' && calidad != 'B' && calidad != 'C') {
            return "Invalido: la calidad debe ser A, B o C";
        }
        if (ubicacion == null || ubicacion.trim().isEmpty()) {
            return "Invalido: falta la ubicacion";
        }
        if (marcaTiempo == null || marcaTiempo.trim().isEmpty()) {
            return "Invalido: falta la marca de tiempo";
        }
        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        try {
            LocalDateTime.parse(marcaTiempo, formato);
        } catch (DateTimeParseException e) {
            return "Invalido: formato de fecha incorrecto"
                    + " (use yyyy-MM-dd HH:mm)";
        }
        return "Valido";
    }

    public boolean esValido() {
        return validar().equals("Valido");
    }

    public double getTemperatura() {
        return temperatura;
    }

    @Override
    public String toString() {
        return String.format(
            "Sensor %d | %s | %s | Temp: %.1f C | Hum: %.1f %%"
            + " | Activo: %b | Calidad: %c",
            id, ubicacion, marcaTiempo, temperatura, humedad,
            activo, calidad);
    }
}
