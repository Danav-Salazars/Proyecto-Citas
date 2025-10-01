package citas;

import javax.swing.*;
import java.awt.*;

public class VentanaLogin extends JFrame {

    private JTextField campoCedula;
    private JPasswordField campoClave;

    public VentanaLogin() {
        setTitle("EPS DVSS - Inicio de Sesión");
        setSize(700, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        GestorDatos.cargarPacientes();
        GestorDatos.cargarCitas();

        JPanel cont = new JPanel(new BorderLayout());
        cont.setBackground(new Color(200, 230, 255)); // Fondo azul clarito
        add(cont);

        JLabel header = new JLabel("EPS DVSS", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 28));
        header.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        cont.add(header, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.white); // Fondo del formulario sigue blanco
        panel.setBorder(BorderFactory.createEmptyBorder(30, 80, 30, 80));
        cont.add(panel, BorderLayout.CENTER);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);

        c.gridx = 0;
        c.gridy = 0;
        c.anchor = GridBagConstraints.WEST;
        panel.add(new JLabel("Cédula:"), c);

        c.gridx = 1;
        campoCedula = new JTextField();
        campoCedula.setFont(new Font("Arial", Font.PLAIN, 20));
        campoCedula.setPreferredSize(new Dimension(300, 36));
        panel.add(campoCedula, c);

        c.gridx = 0;
        c.gridy = 1;
        panel.add(new JLabel("Contraseña:"), c);

        c.gridx = 1;
        campoClave = new JPasswordField();
        campoClave.setFont(new Font("Arial", Font.PLAIN, 20));
        campoClave.setPreferredSize(new Dimension(300, 36));
        panel.add(campoClave, c);

        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 2;
        c.anchor = GridBagConstraints.CENTER;
        JButton botonLogin = new JButton("Entrar");
        botonLogin.setBackground(new Color(45, 140, 240));
        botonLogin.setForeground(Color.white);
        botonLogin.setPreferredSize(new Dimension(180, 36));
        panel.add(botonLogin, c);

        c.gridy = 3;
        JButton botonRegistro = new JButton("Crear cuenta");
        botonRegistro.setBackground(new Color(45, 140, 240));
        botonRegistro.setForeground(Color.white);
        botonRegistro.setPreferredSize(new Dimension(180, 34));
        panel.add(botonRegistro, c);

        botonRegistro.addActionListener(e -> new VentanaRegistro());

        botonLogin.addActionListener(e -> {
            String cedula = campoCedula.getText().trim();
            String clave = new String(campoClave.getPassword());

            if (cedula.isEmpty() || clave.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor complete todos los campos.");
                return;
            }

            Paciente encontrado = null;
            for (Paciente p : GestorDatos.pacientes) {
                if (p.obtenerCedula().equals(cedula)) {
                    encontrado = p;
                    break;
                }
            }

            if (encontrado == null) {
                JOptionPane.showMessageDialog(this, "Cédula o paciente no registrado.");
                return;
            }

            if (!encontrado.obtenerClave().equals(clave)) {
                JOptionPane.showMessageDialog(this, "Datos incorrectos.");
                return;
            }

            new VentanaPrincipal(encontrado);
            dispose();
        });

        setVisible(true);
    }
}
