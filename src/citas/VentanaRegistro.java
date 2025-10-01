package citas;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class VentanaRegistro extends JFrame {

    public VentanaRegistro() {
        setTitle("Crear Cuenta - EPS DVSS");
        setSize(750, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        // Fondo principal azul claro
        JPanel fondo = new JPanel(new BorderLayout());
        fondo.setBackground(new Color(173, 216, 230)); // azul claro
        add(fondo);

        // Encabezado
        JLabel titulo = new JLabel("Crear Cuenta", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titulo.setForeground(new Color(25, 90, 180));
        titulo.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        fondo.add(titulo, BorderLayout.NORTH);

        // Panel central con campos
        JPanel panelCampos = new JPanel(new GridLayout(9, 2, 20, 15));
        panelCampos.setBackground(Color.white);
        panelCampos.setBorder(BorderFactory.createEmptyBorder(30, 80, 30, 80));
        fondo.add(panelCampos, BorderLayout.CENTER);

        JTextField campoNombre = crearCampo("Nombre");
        JTextField campoApellido = crearCampo("Apellido");
        JTextField campoDireccion = crearCampo("Dirección");
        JTextField campoTelefono = crearCampo("Teléfono (10 dígitos)");
        JTextField campoCedula = crearCampo("Cédula (10 dígitos)");
        JTextField campoCorreo = crearCampo("Correo electrónico");
        JTextField campoFechaNacimiento = crearCampo("YYYY-MM-DD");
        JTextField campoBarrio = crearCampo("Barrio");
        JPasswordField campoClave = crearCampoClave("Contraseña");

        panelCampos.add(new JLabel("Nombre:")); panelCampos.add(campoNombre);
        panelCampos.add(new JLabel("Apellido:")); panelCampos.add(campoApellido);
        panelCampos.add(new JLabel("Dirección:")); panelCampos.add(campoDireccion);
        panelCampos.add(new JLabel("Teléfono:")); panelCampos.add(campoTelefono);
        panelCampos.add(new JLabel("Cédula:")); panelCampos.add(campoCedula);
        panelCampos.add(new JLabel("Correo:")); panelCampos.add(campoCorreo);
        panelCampos.add(new JLabel("Fecha de nacimiento:")); panelCampos.add(campoFechaNacimiento);
        panelCampos.add(new JLabel("Barrio:")); panelCampos.add(campoBarrio);
        panelCampos.add(new JLabel("Contraseña:")); panelCampos.add(campoClave);

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 20));
        panelBotones.setBackground(Color.white);

        JButton botonRegistrar = crearBoton("Registrar", new Color(25, 90, 180));
        JButton botonVolver = crearBoton("Volver", new Color(180, 180, 180));

        panelBotones.add(botonRegistrar);
        panelBotones.add(botonVolver);

        fondo.add(panelBotones, BorderLayout.SOUTH);

        // Acción registrar
        botonRegistrar.addActionListener(e -> {
            String nombre = campoNombre.getText().trim();
            String apellido = campoApellido.getText().trim();
            String direccion = campoDireccion.getText().trim();
            String telefono = campoTelefono.getText().trim();
            String cedula = campoCedula.getText().trim();
            String correo = campoCorreo.getText().trim();
            String fechaNacimiento = campoFechaNacimiento.getText().trim();
            String barrio = campoBarrio.getText().trim();
            String clave = new String(campoClave.getPassword()).trim();

            if (nombre.isEmpty() || apellido.isEmpty() || direccion.isEmpty() ||
                    telefono.isEmpty() || cedula.isEmpty() || correo.isEmpty() ||
                    fechaNacimiento.isEmpty() || barrio.isEmpty() || clave.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                return;
            }

            if (!cedula.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(this, "La cédula debe tener 10 dígitos.");
                return;
            }

            if (!telefono.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(this, "El teléfono debe tener 10 dígitos.");
                return;
            }

            if (!(correo.contains("@") && correo.indexOf(".") > correo.indexOf("@"))) {
                JOptionPane.showMessageDialog(this, "Ingrese un correo válido.");
                return;
            }

            if (!fechaNacimiento.matches("\\d{4}-\\d{2}-\\d{2}")) {
                JOptionPane.showMessageDialog(this, "La fecha debe estar en formato YYYY-MM-DD.");
                return;
            }
            try {
                LocalDate fecha = LocalDate.parse(fechaNacimiento, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                if (fecha.isAfter(LocalDate.now())) {
                    JOptionPane.showMessageDialog(this, "La fecha no puede ser en el futuro.");
                    return;
                }
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese una fecha válida.");
                return;
            }

            if (clave.length() < 8 || !clave.matches(".*[A-Z].*") || !clave.contains("*")) {
                JOptionPane.showMessageDialog(this, "Contraseña: mínimo 8 caracteres, una mayúscula y un '*'.");
                return;
            }

            for (Paciente p : GestorDatos.pacientes) {
                if (p.obtenerCedula().equals(cedula)) {
                    JOptionPane.showMessageDialog(this, "La cédula ya está registrada.");
                    return;
                }
            }

            String nombreCompleto = nombre + " " + apellido;
            Paciente paciente = new Paciente(nombreCompleto, cedula, clave, direccion, telefono, correo, fechaNacimiento, barrio);
            GestorDatos.pacientes.add(paciente);
            GestorDatos.guardarPacientes();

            JOptionPane.showMessageDialog(this, "Registrado con éxito. Correo enviado a: " + correo);
            dispose();
            new VentanaLogin();
        });

        // Acción volver
        botonVolver.addActionListener(e -> {
            dispose();
            new VentanaLogin();
        });

        setVisible(true);
    }

    private JTextField crearCampo(String placeholder) {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        campo.setPreferredSize(new Dimension(250, 40));
        campo.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 2, true));
        campo.setForeground(Color.DARK_GRAY);
        campo.setText(placeholder);
        campo.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent e) {
                if (campo.getText().equals(placeholder)) campo.setText("");
            }
            public void focusLost(java.awt.event.FocusEvent e) {
                if (campo.getText().isEmpty()) campo.setText(placeholder);
            }
        });
        return campo;
    }

    private JPasswordField crearCampoClave(String placeholder) {
        JPasswordField campo = new JPasswordField();
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        campo.setPreferredSize(new Dimension(250, 40));
        campo.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 2, true));
        campo.setEchoChar('*');
        return campo;
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        boton.setBackground(color);
        boton.setForeground(Color.white);
        boton.setFocusPainted(false);
        boton.setPreferredSize(new Dimension(180, 45));
        // Efecto hover
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { boton.setBackground(color.darker()); }
            public void mouseExited(java.awt.event.MouseEvent e) { boton.setBackground(color); }
        });
        return boton;
    }
}
