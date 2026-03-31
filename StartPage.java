import javax.swing.*;
import java.awt.*;

public class StartPage extends JFrame {

    public StartPage() {

        setTitle("Library System");
        setSize(300,200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(2,1,10,10));

        JButton userBtn = new JButton("Continue as User");
        JButton adminBtn = new JButton("Continue as Admin");

        add(userBtn);
        add(adminBtn);

        // USER FLOW
        userBtn.addActionListener(e -> {
            new LoginPage();
            dispose();
        });

        // ADMIN FLOW
        adminBtn.addActionListener(e -> {
            new AdminLoginPage();
            dispose();
        });

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new StartPage();
    }
}