package citas;

public class Persona {
    private String nombre;
    private String cedula;

    public Persona(String nombre, String cedula) {
        this.nombre = nombre;
        this.cedula = cedula;
    }

    // 🔹 Métodos obtener
    public String obtenerNombre() {
        return nombre;
    }

    public String obtenerCedula() {
        return cedula;
    }

    // 🔹 Métodos modificar
    public void modificarNombre(String nombre) {
        this.nombre = nombre;
    }
}
