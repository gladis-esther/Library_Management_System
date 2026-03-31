import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class SearchBookForm extends JFrame {

    JTextField txtTitle;
    JTextArea resultArea;

    public SearchBookForm() {

        setTitle("SEARCH BOOK");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // FORM PANEL
        JPanel formPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("Book Title:"));
        txtTitle = new JTextField();
        formPanel.add(txtTitle);

        // RESULT AREA
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(resultArea);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel();

        JButton searchBtn = new JButton("Search");
        JButton backBtn = new JButton("Back");

        buttonPanel.add(searchBtn);
        buttonPanel.add(backBtn);

        // ADD TO FRAME
        add(formPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // ACTIONS
        searchBtn.addActionListener(e -> searchBook());

        backBtn.addActionListener(e -> {
            new MainMenu();
            dispose();
        });

        setVisible(true);
    }

    // ✅ CORRECT PLACE FOR METHOD
    private void searchBook() {

        String title = txtTitle.getText().trim();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter book title");
            return;
        }

        ActivityLogger.log("SEARCH BOOK", title);

        StringBuilder result = new StringBuilder();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(
                     "SELECT * FROM books WHERE title LIKE ?")) {

            pst.setString(1, "%" + title + "%");

            ResultSet rs = pst.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;

                result.append("Book Found!\n\n")
                      .append("Book ID: ").append(rs.getString("book_id")).append("\n")
                      .append("Title: ").append(rs.getString("title")).append("\n")
                      .append("Author: ").append(rs.getString("author")).append("\n")
                      .append("Price: ").append(rs.getInt("price")).append("\n")
                      .append("Quantity: ").append(rs.getInt("quantity")).append("\n\n");
            }

            if (found) {
                resultArea.setText(result.toString());
            } else {
                resultArea.setText("Book not found!");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
           JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new SearchBookForm();
    }
}