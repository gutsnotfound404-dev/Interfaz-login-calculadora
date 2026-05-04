package Interfaz;

import java.awt.*;
import javax.swing.*;

public class InterfazLogin extends JFrame {

    // Servicio compartido entre registro e inicio de sesión
    private UsuarioServicio servicio = new UsuarioServicio();

    // Campos de la pantalla de Login
    private JTextField campUsuario;
    private JPasswordField campContrasena;
    private JLabel lblMensaje;

    public InterfazLogin() {
        setTitle("Iniciar Sesión");
        setSize(320, 280);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Título
        JLabel titulo = new JLabel("Iniciar Sesión", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setBounds(0, 15, 320, 30);
        add(titulo);

        // Usuario
        JLabel lblUser = new JLabel("Usuario:");
        lblUser.setBounds(30, 60, 80, 25);
        add(lblUser);

        campUsuario = new JTextField();
        campUsuario.setBounds(120, 60, 150, 25);
        add(campUsuario);

        // Contraseña
        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setBounds(30, 100, 90, 25);
        add(lblPass);

        campContrasena = new JPasswordField();
        campContrasena.setBounds(120, 100, 150, 25);
        add(campContrasena);

        // Botón Iniciar Sesión
        JButton btnLogin = new JButton("Iniciar Sesión");
        btnLogin.setBounds(30, 145, 130, 30);
        btnLogin.addActionListener(e -> iniciarSesion());
        add(btnLogin);

        // Botón Ir a Registro
        JButton btnRegistro = new JButton("Registrarse");
        btnRegistro.setBounds(170, 145, 100, 30);
        btnRegistro.addActionListener(e -> abrirRegistro());
        add(btnRegistro);

        // Mensaje de error o éxito
        lblMensaje = new JLabel("", SwingConstants.CENTER);
        lblMensaje.setForeground(Color.RED);
        lblMensaje.setBounds(0, 190, 320, 25);
        add(lblMensaje);
    }

    // Valida credenciales y abre la calculadora si son correctas
    private void iniciarSesion() {
        String usuario = campUsuario.getText().trim();
        String contrasena = new String(campContrasena.getPassword());

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            lblMensaje.setText("Completa todos los campos.");
            return;
        }

        if (servicio.iniciarSesion(usuario, contrasena)) {
            lblMensaje.setForeground(new Color(0, 150, 0));
            lblMensaje.setText("¡Bienvenido, " + usuario + "!");

            // Espera 1 segundo y abre la calculadora de suma
            Timer timer = new Timer(2000, ev -> {
                new Interfaz1(usuario).setVisible(true);
                dispose(); // Cierra la ventana de login
            });
            timer.setRepeats(false);
            timer.start();
        } else {
            lblMensaje.setForeground(Color.RED);
            lblMensaje.setText("Usuario o contraseña incorrectos.");
        }
    }

    // Abre la ventana de registro pasando el servicio compartido
    private void abrirRegistro() {
        new InterfazRegistro(servicio, this).setVisible(true);
        setVisible(false);
    }
}
