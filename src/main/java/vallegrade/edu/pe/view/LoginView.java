// src/main/java/vallegrade/edu/pe/view/LoginView.java
package vallegrade.edu.pe.view;

import javax.swing.*;

public class LoginView extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtContraseña;
    private JLabel lblMensaje;

    private static final String USUARIO_CORRECTO = "Conca";
    private static final String CONTRASEÑA_CORRECTA = "123";

    public LoginView() {
        setTitle("LOGIN");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        panel.add(txtUsuario);

        panel.add(new JLabel("Contraseña:"));
        txtContraseña = new JPasswordField();
        panel.add(txtContraseña);

        lblMensaje = new JLabel("");
        panel.add(lblMensaje);

        JButton btnLogin = new JButton("Ingresar");
        btnLogin.addActionListener(e -> validarLogin());
        panel.add(btnLogin);

        add(panel);
        setVisible(true);
    }

    private void validarLogin() {
        String usuario = txtUsuario.getText();
        String contraseña = new String(txtContraseña.getPassword());

        if (usuario.isEmpty() || contraseña.isEmpty()) {
            lblMensaje.setText("Completa todos los campos");
            return;
        }

        if (usuario.equals(USUARIO_CORRECTO) && contraseña.equals(CONTRASEÑA_CORRECTA)) {
            JOptionPane.showMessageDialog(this, "Bienvenido " + usuario);
            dispose();
            new TaskView();
        } else {
            lblMensaje.setText("Credenciales incorrectas");
            txtContraseña.setText("");
        }
    }
}