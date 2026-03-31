import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class RegistrationPage extends JFrame {

    JTextField emailField;
    JPasswordField passwordField;

    public RegistrationPage() {

        setTitle("REGISTER");
        setSize(350,200); // ✅ compact size
        setLocationRelativeTo(null);

        setLayout(new GridLayout(3,2,10,10));

        // ✅ padding
        ((JComponent) getContentPane()).setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        add(new JLabel("Email"));
        emailField = new JTextField(15);
        add(emailField);

        add(new JLabel("Password"));
        passwordField = new JPasswordField(15);
        add(passwordField);

        JButton registerBtn = new JButton("Register");
        JButton backBtn = new JButton("Back");

        add(registerBtn);
        add(backBtn);

        // REGISTER BUTTON (DB)
        registerBtn.addActionListener(e -> {

            String email = emailField.getText();
            String password = new String(passwordField.getPassword());

            if (email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            try {
                Connection con = DBConnection.getConnection();

                String sql = "INSERT INTO users VALUES (?, ?)";
                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, email);
                ps.setString(2, password);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Registered Successfully!");

                con.close();

                new LoginPage();
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "User already exists!");
            }
        });

        // BACK BUTTON
        backBtn.addActionListener(e -> {
            new LoginPage();
            dispose();
        });

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new RegistrationPage();
    }
}