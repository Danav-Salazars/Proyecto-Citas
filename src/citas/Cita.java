package citas;

public class Cita {
    private String especialidad;
    private String fecha;
    private String hora;
    private String medico;
    private String cedulaPaciente;
    private boolean confirmada;
    private boolean cancelada;

    public Cita(String especialidad, String fecha, String hora, String medico, String cedulaPaciente) {
        this.especialidad = especialidad;
        this.fecha = fecha;
        this.hora = hora;
        this.medico = medico;
        this.cedulaPaciente = cedulaPaciente;
        this.confirmada = false;
        this.cancelada = false;
    }

    public String obtenerEspecialidad() {
        return especialidad;
    }

    public String obtenerFecha() {
        return fecha;
    }

    public String obtenerHora() {
        return hora;
    }

    public String obtenerMedico() {
        return medico;
    }

    public String obtenerCedulaPaciente() {
        return cedulaPaciente;
    }

    public boolean estaConfirmada() {
        return confirmada;
    }

    public void modificarConfirmada(boolean confirmada) {
        this.confirmada = confirmada;
    }

    public boolean estaCancelada() {
        return cancelada;
    }

    public void modificarCancelada(boolean cancelada) {
        this.cancelada = cancelada;
    }

    @Override
    public String toString() {
        if (cancelada)
            return fecha + " " + hora + " - " + especialidad + " con " + medico + " (Cancelada)";
        if (confirmada)
            return fecha + " " + hora + " - " + especialidad + " con " + medico + " (Confirmada)";
        return fecha + " " + hora + " - " + especialidad + " con " + medico + " (Pendiente)";
    }
}
