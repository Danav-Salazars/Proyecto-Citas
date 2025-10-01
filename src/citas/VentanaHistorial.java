package citas;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class VentanaHistorial extends JFrame {
    private DefaultListModel<Cita> modelo;

    public VentanaHistorial(Paciente paciente) {
        setTitle("Historial de Citas - " + paciente.obtenerNombre());
        setSize(850, 550);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 250, 255));

        modelo = new DefaultListModel<>();

        // Verificar citas no confirmadas vencidas
        for (Cita cita : GestorDatos.citas) {
            if (!cita.obtenerCedulaPaciente().equals(paciente.obtenerCedula())) continue;

            if (!cita.estaConfirmada() && !cita.estaCancelada()) {
                try {
                    LocalDate fecha = LocalDate.parse(cita.obtenerFecha());
                    LocalTime hora = LocalTime.parse(cita.obtenerHora());
                    LocalDateTime fechaHora = LocalDateTime.of(fecha, hora);

                    if (LocalDateTime.now().plusMinutes(30).isAfter(fechaHora)) {
                        cita.modificarCancelada(true);
                        JOptionPane.showMessageDialog(this,
                                "Tu cita del " + cita.obtenerFecha() +
                                        " a las " + cita.obtenerHora() +
                                        " fue liberada automáticamente por no confirmar con 30 minutos de anticipación.");
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }

        GestorDatos.guardarCitas();

        // Llenar historial
        for (Cita c : GestorDatos.citas) {
            if (c.obtenerCedulaPaciente().equals(paciente.obtenerCedula())) {
                modelo.addElement(c);
            }
        }

        if (modelo.isEmpty()) {
            JLabel mensaje = new JLabel("No has tenido citas aún.", SwingConstants.CENTER);
            mensaje.setFont(new Font("Arial", Font.BOLD, 20));
            mensaje.setForeground(new Color(60, 60, 60));
            add(mensaje, BorderLayout.CENTER);
        } else {
            JList<Cita> lista = new JList<>(modelo);
            lista.setFont(new Font("Arial", Font.PLAIN, 16));
            lista.setSelectionBackground(new Color(45, 140, 240));
            lista.setSelectionForeground(Color.white);
            lista.setFixedCellHeight(40);
            JScrollPane scroll = new JScrollPane(lista);
            scroll.setBorder(BorderFactory.createTitledBorder(
                    BorderFactory.createLineBorder(new Color(45,140,240), 2),
                    "Historial de Citas",
                    0, 0, new Font("Arial", Font.BOLD, 16), new Color(45,140,240)
            ));
            add(scroll, BorderLayout.CENTER);

            // Botones
            JButton botonConfirmar = crearBoton("Confirmar", new Color(45,140,240));
            JButton botonCancelar = crearBoton("Cancelar", new Color(240, 80, 80));
            JButton botonReasignar = crearBoton("Reasignar", new Color(255, 165, 0));
            JButton botonValorar = crearBoton("Valorar", new Color(60, 180, 75));
            JButton botonDescargar = crearBoton("Descargar comprobante", new Color(120, 120, 240));
            JButton botonEliminar = crearBoton("Eliminar", new Color(180, 80, 200));
            JButton botonVolver = crearBoton("Volver", new Color(100, 100, 100));

            JPanel panelBotones = new JPanel();
            panelBotones.setBackground(new Color(245, 250, 255));
            panelBotones.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
            panelBotones.add(botonConfirmar);
            panelBotones.add(botonCancelar);
            panelBotones.add(botonReasignar);
            panelBotones.add(botonValorar);
            panelBotones.add(botonDescargar);
            panelBotones.add(botonEliminar);
            panelBotones.add(botonVolver);
            add(panelBotones, BorderLayout.SOUTH);

            // Acciones
            botonConfirmar.addActionListener(e -> {
                Cita sel = lista.getSelectedValue();
                if (sel != null && !sel.estaCancelada()) {
                    sel.modificarConfirmada(true);
                    GestorDatos.guardarCitas();
                    JOptionPane.showMessageDialog(this, "Correo enviado: Cita confirmada.");
                    lista.repaint();
                }
            });

            botonCancelar.addActionListener(e -> {
                Cita sel = lista.getSelectedValue();
                if (sel != null) {
                    String motivo = JOptionPane.showInputDialog(this, "Motivo de cancelación:");
                    if (motivo != null && !motivo.trim().isEmpty()) {
                        sel.modificarCancelada(true);
                        GestorDatos.guardarCitas();
                        try (PrintWriter pw = new PrintWriter(new FileWriter("cancelaciones.txt", true))) {
                            pw.println("Paciente:" + paciente.obtenerCedula()
                                    + " | Cita: " + sel
                                    + " | Motivo: " + motivo);
                        } catch (Exception ex) { ex.printStackTrace(); }
                        JOptionPane.showMessageDialog(this, "Correo enviado: Cita cancelada.");
                        lista.repaint();
                    }
                }
            });

            botonReasignar.addActionListener(e -> {
                Cita sel = lista.getSelectedValue();
                if (sel != null) {
                    sel.modificarCancelada(true);
                    GestorDatos.guardarCitas();
                    new VentanaCita(paciente).mostrarVentana();
                    ocultarVentana();
                }
            });

            botonValorar.addActionListener(e -> {
                Cita sel = lista.getSelectedValue();
                if (sel != null && sel.estaConfirmada()) {
                    String[] opciones = {"1","2","3","4","5"};
                    String val = (String) JOptionPane.showInputDialog(this,
                            "Califique el servicio (1-5):",
                            "Valoración",
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            opciones,
                            "5");
                    if (val != null) {
                        try (PrintWriter pw = new PrintWriter(new FileWriter("valoraciones.txt", true))) {
                            pw.println("Paciente:" + paciente.obtenerCedula()
                                    + " | Cita: " + sel
                                    + " | Valoración: " + val);
                        } catch (Exception ex) { ex.printStackTrace(); }
                        JOptionPane.showMessageDialog(this, "Gracias por su valoración");
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Solo se pueden valorar citas confirmadas.");
                }
            });

            // ✅ Comprobante solo si la cita está confirmada
            botonDescargar.addActionListener(e -> {
                Cita sel = lista.getSelectedValue();
                if (sel != null) {
                    if (!sel.estaConfirmada()) {
                        JOptionPane.showMessageDialog(this, "Solo puedes descargar comprobante de citas confirmadas.");
                        return;
                    }
                    try (PrintWriter pw = new PrintWriter(new FileWriter(
                            "comprobante_" + paciente.obtenerCedula()
                                    + "_" + sel.obtenerFecha()
                                    + "_" + sel.obtenerHora() + ".txt"))) {

                        pw.println("===== Comprobante de Cita Médica =====");
                        pw.println("Paciente: " + paciente.obtenerNombre());
                        pw.println("Cédula: " + paciente.obtenerCedula());
                        pw.println("Fecha de nacimiento: " + paciente.obtenerFechaNacimiento());
                        pw.println("Barrio: " + paciente.obtenerBarrio());
                        pw.println("----------------------------------------");
                        pw.println("Especialidad: " + sel.obtenerEspecialidad());
                        pw.println("Médico: " + sel.obtenerMedico());
                        pw.println("Fecha: " + sel.obtenerFecha());
                        pw.println("Hora: " + sel.obtenerHora());
                        pw.println("Estado: Confirmada ✅");

                        JOptionPane.showMessageDialog(this,
                                "Comprobante guardado en la carpeta del proyecto.\n" +
                                        "Comprobante enviado al correo: " + paciente.obtenerCorreo());
                    } catch (Exception ex) { ex.printStackTrace(); }
                }
            });

            botonEliminar.addActionListener(e -> {
                Cita sel = lista.getSelectedValue();
                if (sel != null) {
                    if (!sel.estaConfirmada() && !sel.estaCancelada()) {
                        JOptionPane.showMessageDialog(this, "No se pueden eliminar citas pendientes.");
                        return;
                    }
                    int confirm = JOptionPane.showConfirmDialog(this,
                            "¿Seguro que deseas eliminar esta cita del historial?",
                            "Confirmar eliminación",
                            JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        modelo.removeElement(sel);
                        GestorDatos.citas.remove(sel);
                        GestorDatos.guardarCitas();
                    }
                }
            });

            botonVolver.addActionListener(e -> {
                dispose();
                new VentanaPrincipal(paciente);
            });
        }

        mostrarVentana();
    }

    private JButton crearBoton(String texto, Color colorFondo) {
        JButton boton = new JButton(texto);
        boton.setBackground(colorFondo);
        boton.setForeground(Color.white);
        boton.setFont(new Font("Arial", Font.BOLD, 16));
        boton.setFocusPainted(false);
        return boton;
    }

    public void mostrarVentana() {
        setVisible(true);
    }

    public void ocultarVentana() {
        setVisible(false);
    }
}



