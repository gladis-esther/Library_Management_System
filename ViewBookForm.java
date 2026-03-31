import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ViewBookForm extends JFrame {

    JTextArea area;   // ✅ DECLARED HERE (GLOBAL)

    public ViewBookForm() {

        setTitle("VIEW BOOKS");
        setSize(500,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        area = new JTextArea();   // ✅ INITIALIZED HERE
        area.setEditable(false);

        JScrollPane scroll = new JScrollPane(area);

        JPanel buttonPanel = new JPanel();
        JButton loadBtn = new JButton("Load Books");
        JButton backBtn = new JButton("Back");
        buttonPanel.add(loadBtn);
        buttonPanel.add(backBtn);

        add(scroll, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        loadBtn.addActionListener(e -> viewBooks());

        backBtn.addActionListener(e -> {
            new MainMenu();
            dispose();
        });

        setVisible(true);
    }

    public void viewBooks() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM books";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            StringBuilder data = new StringBuilder();

            while (rs.next()) {
                data.append(
                    "ID: ").append(rs.getString("book_id")).append("\n")
                    .append("Title: ").append(rs.getString("title")).append("\n")
                    .append("Author: ").append(rs.getString("author")).append("\n")
                    .append("Price: ").append(rs.getInt("price")).append("\n")
                    .append("Quantity: ").append(rs.getInt("quantity")).append("\n\n");
            }

            area.setText(data.toString());   // ✅ NOW WORKS

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading books");
        }
    }

    public static void main(String[] args) {
        new ViewBookForm();
    }
}