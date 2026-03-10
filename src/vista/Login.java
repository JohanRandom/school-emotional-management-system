package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import vista.MenuPrincipal;

public class Login extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnIngresar;
    private JButton btnRegistrarse;
    private JLabel lblOlvido;

    public Login() {

        setTitle("Sistema de Gestión Emocional Escolar");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        // ========= FONDO =========       
        ImageIcon icon = new ImageIcon(getClass().getResource("/imagenes/fondo_login.png"));

        Image imagen = icon.getImage().getScaledInstance(900, 500, Image.SCALE_SMOOTH);
        ImageIcon fondo = new ImageIcon(imagen);

        JLabel lblFondo = new JLabel(fondo);
        lblFondo.setBounds(0, 0, 900, 480);
        add(lblFondo);

        // ========= PANEL CENTRAL =========
        JPanel panel = new JPanel();
        panel.setLayout(null);
        setResizable(false);
        panel.setBounds(275, 100, 350, 300);
        panel.setBackground(new Color(0, 0, 0, 180)); // Transparente oscuro
        panel.setBorder(BorderFactory.createLineBorder(new Color(0,150,255), 2));
        lblFondo.add(panel);

        JLabel titulo = new JLabel("INICIAR SESIÓN");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setBounds(80, 20, 250, 30);
        panel.add(titulo);

        JLabel lblUsuario = new JLabel("Usuario");
        lblUsuario.setForeground(Color.WHITE);
        lblUsuario.setBounds(40, 80, 100, 25);
        panel.add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(40, 105, 260, 30);
        panel.add(txtUsuario);

        JLabel lblPassword = new JLabel("Contraseña");
        lblPassword.setForeground(Color.WHITE);
        lblPassword.setBounds(40, 145, 100, 25);
        panel.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(40, 170, 260, 30);
        panel.add(txtPassword);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(40, 215, 260, 35);
        btnIngresar.setBackground(new Color(0,150,255));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFocusPainted(false);
        btnIngresar.setBorder(null);
        panel.add(btnIngresar);

        btnRegistrarse = new JButton("Registrarse");
        btnRegistrarse.setBounds(40, 255, 120, 25);
        btnRegistrarse.setBackground(new Color(40,40,40));
        btnRegistrarse.setForeground(Color.WHITE);
        btnRegistrarse.setFocusPainted(false);
        btnRegistrarse.setBorder(null);
        panel.add(btnRegistrarse);

        lblOlvido = new JLabel("¿Olvidaste contraseña?");
        lblOlvido.setForeground(new Color(0,150,255));
        lblOlvido.setBounds(170, 255, 180, 25);
        panel.add(lblOlvido);

        // ========= EVENTOS =========

        btnIngresar.addActionListener(e -> validarLogin());
        getRootPane().setDefaultButton(btnIngresar);

        btnRegistrarse.addActionListener(e -> {
            new RegistroUsuario().setVisible(true);
            dispose();
        });

        lblOlvido.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                recuperarCuenta();
            }
        });

        setVisible(true);
    }

    private void validarLogin() {

        String usuario = txtUsuario.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (usuario.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Debe ingresar usuario y contraseña",
                    "Campos Vacíos",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {

            java.sql.Connection con = conexion.ConexionBD.conectar();

            String sql = "SELECT * FROM usuario WHERE nombreu=? AND contrasena=? AND estado=1";

            java.sql.PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, password);

            java.sql.ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String nombreUsuario = rs.getString("nombreu");
                int idPerfil = rs.getInt("idperfil");

                /*JOptionPane.showMessageDialog(this,
                        "Bienvenido " + nombreUsuario);*/

                new MenuPrincipal(nombreUsuario, idPerfil).setVisible(true);
                dispose();

            } else {
                JOptionPane.showMessageDialog(this,
                        "Usuario o contraseña incorrectos",
                        "Error de Acceso",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error en la conexión",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void recuperarCuenta() {
        
        lblOlvido.setCursor(new Cursor(Cursor.HAND_CURSOR));

        String usuario = JOptionPane.showInputDialog(this,
                "Ingrese su usuario para recuperar la cuenta");

        if (usuario == null || usuario.trim().isEmpty()) {
            return;
        }

        try {

            java.sql.Connection con = conexion.ConexionBD.conectar();
            String sql = "SELECT u.nombreu, u.contrasena, p.correo " +
                         "FROM usuario u " +
                         "JOIN persona p ON u.idpersona = p.idpersona " +
                         "WHERE u.nombreu=?";

            java.sql.PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usuario);

            java.sql.ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String correo = rs.getString("correo");

                /*JOptionPane.showMessageDialog(this,
                        "Su usuario y contraseña fue enviado al correo registrado:\n" + correo);*/
                String usuarioRec = rs.getString("nombreu");
                String passRec = rs.getString("contrasena");

                JOptionPane.showMessageDialog(this,
                        "RECUPERACIÓN DE CUENTA\n\n"
                        + "Usuario: " + usuarioRec + "\n"
                        + "Contraseña: " + passRec + "\n\n"
                        + "Se envió al correo:\n" + correo);

                System.out.println("===== ENVIO DE CORREO =====");
                System.out.println("Para: " + correo);
                System.out.println("Usuario: " + usuarioRec);
                System.out.println("Contraseña: " + passRec);
                System.out.println("Correo enviado correctamente");

            } else {

                JOptionPane.showMessageDialog(this,
                        "El usuario no se encuentra registrado",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al recuperar cuenta");
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}