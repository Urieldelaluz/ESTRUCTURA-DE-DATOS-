/**
 * Programa principal: agrupa registros de sensores en un arreglo,
 * los valida uno por uno y resume los resultados.
 */
public class ValidadorRegistros {
    public static void main(String[] args) {
        // Estructura contenedora: arreglo de objetos RegistroSensor
        RegistroSensor[] registros = {
            new RegistroSensor(1, 24.0, 55.0, true, 'A',
                    "Laboratorio", "2026-12-14 08:30"),
            new RegistroSensor(2, 30.0, 40.5, true, 'B',
                    "Patio", "2026-12-14 09:00"),
            new RegistroSensor(3, 85.0, 50.0, true, 'A',
                    "Azotea", "2026-12-14 09:15"),
            new RegistroSensor(4, 22.0, 120.0, false, 'C',
                    "Bodega", "2026-12-14 09:30"),
            new RegistroSensor(5, 20.0, 45.0, true, 'A',
                    "", "2026-12-14 09:45"),
            new RegistroSensor(6, 23.0, 60.0, true, 'B',
                    "Biblioteca", "14/12/2026"),
            new RegistroSensor(7, 21.5, 48.0, true, 'X',
                    "Gimnasio", "2026-12-14 10:00")
        };

        int validos = 0;
        int invalidos = 0;
        double sumaTemperatura = 0;

        System.out.println("=== Validacion de registros de sensores ===");
        for (RegistroSensor registro : registros) {
            String resultado = registro.validar();
            System.out.println(registro + " -> " + resultado);
            if (registro.esValido()) {
                validos++;
                sumaTemperatura += registro.getTemperatura();
            } else {
                invalidos++;
            }
        }

        System.out.println("-------------------------------------------");
        System.out.println("Registros validos:   " + validos);
        System.out.println("Registros invalidos: " + invalidos);
        if (validos > 0) {
            double promedio = sumaTemperatura / validos;
            System.out.printf(
                "Temperatura promedio (validos): %.2f C%n", promedio);
        }
    }
}
