package Interfaz;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class InterfazRegistro extends JFrame {

    private UsuarioServicio servicio;
    private JFrame ventanaAnterior;

    private JTextField campUsuario;
    private JPasswordField campContrasena, campConfirmar;
    private JLabel lblMensaje;

    public InterfazRegistro(UsuarioServicio servicio, JFrame ventanaAnterior) {
        this.servicio = servicio;
        this.ventanaAnterior = ventanaAnterior;

        setTitle("Registro de Usuario");
        setSize(340, 310);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Título
        JLabel titulo = new JLabel("Crear Cuenta", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setBounds(0, 15, 340, 30);
        add(titulo);

        // Usuario
        JLabel lblUser = new JLabel("Usuario:");
        lblUser.setBounds(30, 60, 90, 25);
        add(lblUser);

        campUsuario = new JTextField();
        campUsuario.setBounds(140, 60, 160, 25);
        add(campUsuario);

        // Contraseña
        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setBounds(30, 100, 90, 25);
        add(lblPass);

        campContrasena = new JPasswordField();
        campContrasena.setBounds(140, 100, 160, 25);
        add(campContrasena);

        // Confirmar contraseña
        JLabel lblConf = new JLabel("Confirmar:");
        lblConf.setBounds(30, 140, 90, 25);
        add(lblConf);

        campConfirmar = new JPasswordField();
        campConfirmar.setBounds(140, 140, 160, 25);
        add(campConfirmar);

        // Botón Registrar
        JButton btnReg = new JButton("Registrar");
        btnReg.setBounds(50, 185, 100, 30);
        btnReg.addActionListener(e -> registrar());
        add(btnReg);

        // Botón Volver
        JButton btnVolver = new JButton("Volver");
        btnVolver.setBounds(180, 185, 100, 30);
        btnVolver.addActionListener(e -> volver());
        add(btnVolver);

        // Mensaje
        lblMensaje = new JLabel("", SwingConstants.CENTER);
        lblMensaje.setForeground(Color.RED);
        lblMensaje.setBounds(0, 230, 340, 25);
        add(lblMensaje);
    }

    private void registrar() {
        String usuario    = campUsuario.getText().trim();
        String contrasena = new String(campContrasena.getPassword());
        String confirmar  = new String(campConfirmar.getPassword());

        // Validaciones
        if (usuario.isEmpty() || contrasena.isEmpty()) {
            lblMensaje.setText("Completa todos los campos.");
            return;
        }
        if (usuario.length() < 4) {
            lblMensaje.setText("El usuario debe tener al menos 4 caracteres.");
            return;
        }
        if (!contrasena.equals(confirmar)) {
            lblMensaje.setText("Las contraseñas no coinciden.");
            return;
        }
        if (contrasena.length() < 6) {
            lblMensaje.setText("La contraseña debe tener al menos 6 caracteres.");
            return;
        }

        // Intentar registrar
        if (servicio.registrar(usuario, contrasena)) {
            lblMensaje.setForeground(new Color(0, 150, 0));
            lblMensaje.setText("¡Cuenta creada! Volviendo al login...");

            Timer timer = new Timer(1200, e -> volver());
            timer.setRepeats(false);
            timer.start();
        } else {
            lblMensaje.setForeground(Color.RED);
            lblMensaje.setText("Ese nombre de usuario ya existe.");
        }
    }

    private void volver() {
        ventanaAnterior.setVisible(true);
        dispose();
    }
}