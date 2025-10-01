package citas;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorDatos {
    public static List<Paciente> pacientes = new ArrayList<>();
    public static List<Cita> citas = new ArrayList<>();

    // 🔹 Cargar pacientes desde archivo
    public static void cargarPacientes() {
        try (BufferedReader br = new BufferedReader(new FileReader("pacientes.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] datos = line.split(",");

                // Validar que haya los 8 campos
                if (datos.length >= 8) {
                    pacientes.add(new Paciente(
                            datos[0], // nombre
                            datos[1], // cedula
                            datos[2], // clave
                            datos[3], // direccion
                            datos[4], // telefono
                            datos[5], // correo
                            datos[6], // fecha nacimiento
                            datos[7]  // barrio
                    ));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 🔹 Guardar pacientes en archivo
    public static void guardarPacientes() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("pacientes.txt"))) {
            for (Paciente p : pacientes) {
                pw.println(
                        p.obtenerNombre() + "," +
                                p.obtenerCedula() + "," +
                                p.obtenerClave() + "," +
                                p.obtenerDireccion() + "," +
                                p.obtenerTelefono() + "," +
                                p.obtenerCorreo() + "," +
                                p.obtenerFechaNacimiento() + "," +
                                p.obtenerBarrio()
                );
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 🔹 Cargar citas desde archivo
    public static void cargarCitas() {
        try (BufferedReader br = new BufferedReader(new FileReader("citas.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] datos = line.split(",");

                if (datos.length >= 6) {
                    Cita cita = new Cita(
                            datos[0], // especialidad
                            datos[1], // fecha
                            datos[2], // hora
                            datos[3], // medico
                            datos[4]  // cedulaPaciente
                    );

                    if ("true".equalsIgnoreCase(datos[5]))
                        cita.modificarConfirmada(true);

                    if (datos.length >= 7 && "true".equalsIgnoreCase(datos[6]))
                        cita.modificarCancelada(true);

                    citas.add(cita);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 🔹 Guardar citas en archivo
    public static void guardarCitas() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("citas.txt"))) {
            for (Cita c : citas) {
                pw.println(
                        c.obtenerEspecialidad() + "," +
                                c.obtenerFecha() + "," +
                                c.obtenerHora() + "," +
                                c.obtenerMedico() + "," +
                                c.obtenerCedulaPaciente() + "," +
                                c.estaConfirmada() + "," +
                                c.estaCancelada()
                );
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
