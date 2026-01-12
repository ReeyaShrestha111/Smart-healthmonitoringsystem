package View;

import javax.swing.*;
import java.awt.*;

public class RegisterView extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField, confirmField;
    private JButton registerBtn, backBtn;
    private JLabel errorLabel;

    public RegisterView() {
        setTitle("SHMS Register");
        setSize(400, 300);
        setLayout(null);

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

        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setBounds(20, 100, 120, 25);
        add(confirmLabel);
        confirmField = new JPasswordField();
        confirmField.setBounds(150, 100, 180, 25);
        add(confirmField);

        registerBtn = new JButton("Register");
        registerBtn.setBounds(130, 140, 100, 30);
        add(registerBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(240, 140, 100, 30);
        add(backBtn);

        errorLabel = new JLabel("");
        errorLabel.setForeground(Color.RED);
        errorLabel.setBounds(20, 180, 350, 25);
        add(errorLabel);
    }

    public String getUsername() {
        return usernameField.getText();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public String getConfirmPassword() {
        return new String(confirmField.getPassword());
    }

    public void setError(String msg) {
        errorLabel.setText(msg);
    }

    public JButton getRegisterBtn() {
        return registerBtn;
    }

    public JButton getBackBtn() {
        return backBtn;
    }

    public void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
        confirmField.setText("");
    }
}
