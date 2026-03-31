import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

    public MainMenu() {

        setTitle("MAIN MENU");
        setSize(700,500);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6,1,15,15));

        JButton addBtn = new JButton("Add Book");
        JButton searchBtn = new JButton("Search Book");
        JButton deleteBtn = new JButton("Delete Book");
        JButton viewBtn = new JButton("View Books");
        JButton logoutBtn = new JButton("Logout");

        add(addBtn);
        add(searchBtn);
        add(deleteBtn);
        add(viewBtn);
        add(logoutBtn);

        addBtn.addActionListener(e -> {
            new AddBookForm();
            dispose();
        });

        searchBtn.addActionListener(e -> {
            new SearchBookForm();
            dispose();
        });

        deleteBtn.addActionListener(e -> {
            new DeleteBookForm();
            dispose();
        });

        viewBtn.addActionListener(e -> {
            new ViewBookForm();
            dispose();
        });

        logoutBtn.addActionListener(e -> {
            new LoginPage();
            dispose();
        });

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}






