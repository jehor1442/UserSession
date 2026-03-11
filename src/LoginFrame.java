import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    JTextField loginField;
    JPasswordField passwordField;
    JButton loginButton;

    public LoginFrame() {
        setTitle("Logowanie");
        setSize(300,150);
        setLayout(new GridLayout(3,2));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Login:"));
        loginField = new JTextField();
        add(loginField);

        add(new JLabel("Hasło:"));
        passwordField = new JPasswordField();
        add(passwordField);

        loginButton = new JButton("Zaloguj");
        add(loginButton);

        loginButton.addActionListener(e -> login());

        setVisible(true);
    }

    private void login() {

        String login = loginField.getText();
        String password = new String(passwordField.getPassword());

        if(login.equals("admin") && password.equals("admin123")) {
            Session.login("admin", "ADMIN");
            openMain();
        }
        else if(login.equals("user") && password.equals("user123")) {
            Session.login("user", "USER");
            openMain();
        }
        else {
            JOptionPane.showMessageDialog(this,"Błędne dane");
        }
    }

    private void openMain() {
        new MainFrame();
        dispose();
    }
}