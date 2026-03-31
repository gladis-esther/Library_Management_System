import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginPage extends JFrame {

    JTextField emailField;
    JPasswordField passwordField;

    public LoginPage() {

        setTitle("LOGIN");
        setSize(350,200); // ✅ reduced size (fix stretch)
        setLocationRelativeTo(null);

        setLayout(new GridLayout(3,2,10,10)); // ✅ better spacing

        // ✅ padding around content
        ((JComponent) getContentPane()).setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        add(new JLabel("Email"));
        emailField = new JTextField(15); // ✅ fixed width
        add(emailField);

        add(new JLabel("Password"));
        passwordField = new JPasswordField(15); // ✅ fixed width
        add(passwordField);

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("New User? Register");

        add(loginBtn);
        add(registerBtn);

        // ✅ LOGIN BUTTON (DATABASE)
        loginBtn.addActionListener(e -> {

            String email = emailField.getText();
            String password = new String(passwordField.getPassword());

            if (email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            try {
                Connection con = DBConnection.getConnection();

                String sql = "SELECT * FROM users WHERE email=? AND password=?";
                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, email);
                ps.setString(2, password);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Login Successful");
                    ActivityLogger.log("LOGIN", email);
                    new MainMenu();
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Login");
                }

                con.close();

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Database Error!");
            }
        });

        // REGISTER BUTTON
        registerBtn.addActionListener(e -> {
            new RegistrationPage();
            dispose();
        });

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}