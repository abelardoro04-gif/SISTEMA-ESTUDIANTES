// Clase principal
// Aquí se crean los objetos y se prueban los métodos

public class Main {

    public static void main(String[] args) {

        // Instanciación de objetos
        Estudiante estudiante1 = new Estudiante("Brandon Rodríguez", "A12345", "Ingeniería en Sistemas", 8.5);

        // Uso de métodos
        estudiante1.mostrarInformacion();

        System.out.println("\nActualizando promedio...\n");

        estudiante1.actualizarPromedio(9.2);

        System.out.println("\nInformación actualizada:\n");
        estudiante1.mostrarInformacion();
    }
}