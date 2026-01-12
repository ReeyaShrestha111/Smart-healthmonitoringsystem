package View;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginBtn, registerBtn;
    private JLabel errorLabel;

    public LoginView() {
        setTitle("SHMS Login");
        setSize(400, 250);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(20, 20, 100, 25);
        add(userLabel);
        usernameField = new JTextField();
        usernameField.setBounds(130, 20, 200, 25);
        add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(20, 60, 100, 25);
        add(passLabel);
        passwordField = new JPasswordField();
        passwordField.setBounds(130, 60, 200, 25);
        add(passwordField);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(130, 100, 100, 30);
        add(loginBtn);

        registerBtn = new JButton("Register");
        registerBtn.setBounds(240, 100, 100, 30);
        add(registerBtn);

        errorLabel = new JLabel("");
        errorLabel.setForeground(Color.RED);
        errorLabel.setBounds(20, 140, 350, 25);
        add(errorLabel);
    }

    public String getUsername() {
        return usernameField.getText();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public void setError(String msg) {
        errorLabel.setText(msg);
    }

    public JButton getLoginBtn() {
        return loginBtn;
    }

    public JButton getRegisterBtn() {
        return registerBtn;
    }

    public void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
    }
}
