package citas;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class VentanaCita extends JFrame {

    public VentanaCita(Paciente paciente) {
        setTitle("Agendar Cita - EPS DVSS");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setBackground(new Color(240, 248, 255));
        add(contenedor);

        JLabel titulo = new JLabel("Agendar Cita", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titulo.setForeground(new Color(20, 90, 200));
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        contenedor.add(titulo, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(5, 2, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));
        panel.setBackground(Color.white);

        String[] especialidades = {"Medicina General", "Pediatría", "Ginecología", "Cardiología", "Ortopedia"};
        JComboBox<String> espBox = new JComboBox<>(especialidades);
        espBox.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        int anio = LocalDate.now().getYear();
        ArrayList<String> diasOct = new ArrayList<>();
        for (int d = 1; d <= 31; d++) {
            String dd = (d < 10) ? "0" + d : String.valueOf(d);
            diasOct.add(anio + "-10-" + dd);
        }
        JComboBox<String> fechaBox = new JComboBox<>(diasOct.toArray(new String[0]));
        fechaBox.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        ArrayList<String> horas = new ArrayList<>();
        LocalTime hora = LocalTime.of(7, 0);
        LocalTime ultima = LocalTime.of(19, 20);
        while (!hora.isAfter(ultima)) {
            horas.add(hora.toString());
            hora = hora.plusMinutes(40);
        }
        JComboBox<String> horaBox = new JComboBox<>(horas.toArray(new String[0]));
        horaBox.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        String[] medicos = {"Dr. Gómez", "Dra. Rodríguez", "Dr. Pérez", "Dra. Martínez", "Dr. Castro"};
        JComboBox<String> medicoBox = new JComboBox<>(medicos);
        medicoBox.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        panel.add(crearEtiqueta("Especialidad:"));
        panel.add(espBox);
        panel.add(crearEtiqueta("Fecha (solo octubre):"));
        panel.add(fechaBox);
        panel.add(crearEtiqueta("Hora (inicio):"));
        panel.add(horaBox);
        panel.add(crearEtiqueta("Médico:"));
        panel.add(medicoBox);

        contenedor.add(panel, BorderLayout.CENTER);

        // PANEL BOTONES
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(Color.white);
        panelBotones.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));

        JButton botonAgendar = new JButton("Agendar Cita");
        botonAgendar.setBackground(new Color(20, 90, 200));
        botonAgendar.setForeground(Color.white);
        botonAgendar.setFont(new Font("Segoe UI", Font.BOLD, 18));
        botonAgendar.setPreferredSize(new Dimension(200, 45));

        JButton botonVolver = new JButton("Volver");
        botonVolver.setBackground(new Color(200, 20, 50));
        botonVolver.setForeground(Color.white);
        botonVolver.setFont(new Font("Segoe UI", Font.BOLD, 18));
        botonVolver.setPreferredSize(new Dimension(150, 45));

        panelBotones.add(botonAgendar);
        panelBotones.add(botonVolver);

        contenedor.add(panelBotones, BorderLayout.SOUTH);

        botonAgendar.addActionListener(e -> {
            String fechaSeleccionada = (String) fechaBox.getSelectedItem();
            String horaSeleccionada = (String) horaBox.getSelectedItem();
            String especialidadSeleccionada = (String) espBox.getSelectedItem();
            String medicoSeleccionado = (String) medicoBox.getSelectedItem();

            for (Cita c : GestorDatos.citas) {
                if (!c.obtenerCedulaPaciente().equals(paciente.obtenerCedula())) continue;

                if (c.obtenerFecha().equals(fechaSeleccionada) &&
                        c.obtenerEspecialidad().equals(especialidadSeleccionada) &&
                        !c.estaCancelada()) {
                    JOptionPane.showMessageDialog(this, "Ya tienes una cita de esa especialidad ese día.");
                    return;
                }

                if (c.obtenerFecha().equals(fechaSeleccionada) &&
                        c.obtenerHora().equals(horaSeleccionada) &&
                        !c.estaCancelada()) {
                    JOptionPane.showMessageDialog(this, "Ya tienes otra cita a esa hora.");
                    return;
                }
            }

            Cita nueva = new Cita(
                    especialidadSeleccionada,
                    fechaSeleccionada,
                    horaSeleccionada,
                    medicoSeleccionado,
                    paciente.obtenerCedula()
            );

            GestorDatos.citas.add(nueva);
            GestorDatos.guardarCitas();

            JOptionPane.showMessageDialog(this,
                    "Cita creada. Comprobante y confirmación enviados al correo: "
                            + paciente.obtenerCorreo());

            ocultarVentana();
        });

        botonVolver.addActionListener(e -> {
            ocultarVentana();
        });

        mostrarVentana();
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Segoe UI", Font.BOLD, 16));
        etiqueta.setForeground(new Color(20, 90, 200));
        return etiqueta;
    }

    public void mostrarVentana() {
        setVisible(true);
    }

    public void ocultarVentana() {
        setVisible(false);
    }
}
