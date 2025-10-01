package citas;

public class Paciente {
    private String nombre;
    private String cedula;
    private String clave;
    private String direccion;
    private String telefono;
    private String correo;
    private String fechaNacimiento;
    private String barrio;

    public Paciente(String nombre, String cedula, String clave, String direccion, String telefono, String correo, String fechaNacimiento, String barrio) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.clave = clave;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.fechaNacimiento = fechaNacimiento;
        this.barrio = barrio;
    }

    // 🔹 Métodos obtener
    public String obtenerNombre() {
        return nombre;
    }

    public String obtenerCedula() {
        return cedula;
    }

    public String obtenerClave() {
        return clave;
    }

    public String obtenerDireccion() {
        return direccion;
    }

    public String obtenerTelefono() {
        return telefono;
    }

    public String obtenerCorreo() {
        return correo;
    }

    public String obtenerFechaNacimiento() {
        return fechaNacimiento;
    }

    public String obtenerBarrio() {
        return barrio;
    }

    // 🔹 Métodos modificar
    public void modificarNombre(String nombre) {
        this.nombre = nombre;
    }

    public void modificarClave(String clave) {
        this.clave = clave;
    }

    public void modificarDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void modificarTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void modificarCorreo(String correo) {
        this.correo = correo;
    }

    public void modificarFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void modificarBarrio(String barrio) {
        this.barrio = barrio;
    }
}
