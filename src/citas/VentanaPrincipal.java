package citas;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private Paciente paciente;

    public VentanaPrincipal(Paciente paciente) {
        this.paciente = paciente;

        setTitle("EPS DVSS - Menú");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel fondo = new JPanel(new BorderLayout());
        fondo.setBackground(new Color(173, 216, 230));
        add(fondo);

        JLabel titulo = new JLabel("Bienvenido", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 48));
        titulo.setForeground(new Color(20, 60, 100));
        titulo.setBorder(BorderFactory.createEmptyBorder(50, 0, 50, 0));
        fondo.add(titulo, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new GridLayout(2, 2, 40, 40));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(50, 100, 100, 100));
        panelBotones.setBackground(new Color(173, 216, 230));

        JButton btnCita = crearBoton("Solicitar Cita", Color.decode("#1E3A8A"));
        JButton btnHistorial = crearBoton("Historial", Color.decode("#10B981"));
        JButton btnActualizar = crearBoton("Actualizar Datos", Color.decode("#FBBF24"));
        JButton btnSalir = crearBoton("Salir", Color.decode("#EF4444"));

        panelBotones.add(btnCita);
        panelBotones.add(btnHistorial);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnSalir);

        fondo.add(panelBotones, BorderLayout.CENTER);

        btnCita.addActionListener(e -> new VentanaCita(paciente).mostrarVentana());
        btnHistorial.addActionListener(e -> new VentanaHistorial(paciente).mostrarVentana());
        btnActualizar.addActionListener(e -> new VentanaActualizar(paciente));
        btnSalir.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Gracias por visitarnos, te esperamos próximamente 💙");
            dispose();
        });

        setVisible(true);
    }

    private JButton crearBoton(String texto, Color colorFondo) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 22));
        boton.setBackground(colorFondo);
        boton.setForeground(Color.white);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        boton.setPreferredSize(new Dimension(250, 80));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { boton.setBackground(colorFondo.darker()); }
            public void mouseExited(java.awt.event.MouseEvent e) { boton.setBackground(colorFondo); }
        });

        return boton;
    }
}
