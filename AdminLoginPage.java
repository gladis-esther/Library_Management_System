import javax.swing.*;
import java.awt.*;

public class AdminLoginPage extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public AdminLoginPage() {

        setTitle("Admin Login");
        setSize(300,200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3,2,10,10));

        add(new JLabel("Username"));
        usernameField = new JTextField();
        add(usernameField);

        add(new JLabel("Password"));
        passwordField = new JPasswordField();
        add(passwordField);

        JButton loginBtn = new JButton("Login");
        JButton backBtn = new JButton("Back");

        add(loginBtn);
        add(backBtn);

        // ADMIN LOGIN CHECK
        loginBtn.addActionListener(e -> {

            String user = usernameField.getText();
            String pass = new String(passwordField.getPassword());

            if(user.equals("gladis_esther") && pass.equals("esther@123")) {
                JOptionPane.showMessageDialog(this,"Admin Login Successful");
                new AdminDashboard();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Invalid Admin Credentials");
            }
        });

        backBtn.addActionListener(e -> {
            new StartPage();
            dispose();
        });

        setVisible(true);
    }
}
