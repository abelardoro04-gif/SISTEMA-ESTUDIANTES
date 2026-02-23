// Clase Estudiante
// Representa a un estudiante con sus datos básicos

public class Estudiante {

    // Atributos
    private String nombre;
    private String matricula;
    private String carrera;
    private double promedio;

    // Constructor
    public Estudiante(String nombre, String matricula, String carrera, double promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.carrera = carrera;
        this.promedio = promedio;
    }

    // Método para mostrar información
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Carrera: " + carrera);
        System.out.println("Promedio: " + promedio);
    }

    // Método para actualizar promedio
    public void actualizarPromedio(double nuevoPromedio) {
        this.promedio = nuevoPromedio;
        System.out.println("Promedio actualizado correctamente.");
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public double getPromedio() {
        return promedio;
    }
}