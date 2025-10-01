package citas;

import javax.swing.*;
import java.awt.*;

public class VentanaActualizar extends JFrame {
    private Paciente paciente;

    public VentanaActualizar(Paciente paciente) {
        this.paciente = paciente;

        setTitle("Actualizar Datos - EPS DVSS");
        setSize(750, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // ====== Fondo principal ======
        JPanel cont = new JPanel(new BorderLayout());
        cont.setBackground(new Color(245, 248, 255));
        add(cont);

        // ====== Encabezado elegante ======
        JPanel header = new JPanel();
        header.setBackground(new Color(60, 130, 250));
        header.setPreferredSize(new Dimension(getWidth(), 100));
        header.setLayout(new GridBagLayout());

        JLabel titulo = new JLabel("Actualizar Datos");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titulo.setForeground(Color.white);
        header.add(titulo);

        cont.add(header, BorderLayout.NORTH);

        // ====== Panel central con campos ======
        JPanel panel = new JPanel();
        panel.setBackground(Color.white);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        panel.setLayout(new GridLayout(5, 2, 20, 20));

        // Campos
        JTextField campoDireccion = crearCampo(paciente.obtenerDireccion());
        JTextField campoTelefono = crearCampo(paciente.obtenerTelefono());
        JTextField campoCorreo = crearCampo(paciente.obtenerCorreo());
        JTextField campoBarrio = crearCampo(paciente.obtenerBarrio());

        panel.add(new JLabel("Dirección:")); panel.add(campoDireccion);
        panel.add(new JLabel("Teléfono (10 dígitos):")); panel.add(campoTelefono);
        panel.add(new JLabel("Correo:")); panel.add(campoCorreo);
        panel.add(new JLabel("Barrio:")); panel.add(campoBarrio);

        cont.add(panel, BorderLayout.CENTER);

        // ====== Botones con estilo moderno ======
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(new Color(245, 248, 255));
        panelBotones.setLayout(new FlowLayout(FlowLayout.CENTER, 25, 15));

        JButton botonActualizar = crearBoton("Actualizar", new Color(60, 130, 250));
        JButton botonVolver = crearBoton("Volver", new Color(120, 120, 120));

        panelBotones.add(botonActualizar);
        panelBotones.add(botonVolver);
        cont.add(panelBotones, BorderLayout.SOUTH);

        // ====== Acciones ======
        botonActualizar.addActionListener(e -> {
            String direccion = campoDireccion.getText().trim();
            String telefono = campoTelefono.getText().trim();
            String correo = campoCorreo.getText().trim();
            String barrio = campoBarrio.getText().trim();

            if (direccion.isEmpty() || telefono.isEmpty() || correo.isEmpty() || barrio.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                return;
            }

            if (!telefono.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(this, "El teléfono debe tener exactamente 10 dígitos.");
                return;
            }

            if (!(correo.contains("@") && correo.indexOf(".") > correo.indexOf("@"))) {
                JOptionPane.showMessageDialog(this, "Ingrese un correo válido (ejemplo@dominio.com).");
                return;
            }

            paciente.modificarDireccion(direccion);
            paciente.modificarTelefono(telefono);
            paciente.modificarCorreo(correo);
            paciente.modificarBarrio(barrio);

            GestorDatos.guardarPacientes();

            JOptionPane.showMessageDialog(this, "Datos actualizados correctamente.");
            dispose();
            new VentanaPrincipal(paciente);
        });

        botonVolver.addActionListener(e -> {
            dispose();
            new VentanaPrincipal(paciente);
        });

        setVisible(true);
    }

    private JTextField crearCampo(String texto) {
        JTextField campo = new JTextField(texto);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 2),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return campo;
    }

    private JButton crearBoton(String texto, Color colorFondo) {
        JButton boton = new JButton(texto);
        boton.setBackground(colorFondo);
        boton.setForeground(Color.white);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        // Efecto hover
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) { boton.setBackground(colorFondo.darker()); }
            public void mouseExited(java.awt.event.MouseEvent evt) { boton.setBackground(colorFondo); }
        });
        return boton;
    }
}
