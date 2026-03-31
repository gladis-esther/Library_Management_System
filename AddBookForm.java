import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddBookForm extends JFrame {

    JTextField txtId, txtTitle, txtAuthor, txtPrice, txtQuantity;
    JButton btnSave, btnReset;

    public AddBookForm() {

        setTitle("ADD BOOK");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // FORM PANEL
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        formPanel.add(new JLabel("Book ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Title:"));
        txtTitle = new JTextField();
        formPanel.add(txtTitle);

        formPanel.add(new JLabel("Author:"));
        txtAuthor = new JTextField();
        formPanel.add(txtAuthor);

        formPanel.add(new JLabel("Price:"));
        txtPrice = new JTextField();
        formPanel.add(txtPrice);

        formPanel.add(new JLabel("Quantity:"));
        txtQuantity = new JTextField();
        formPanel.add(txtQuantity);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel();

        btnSave = new JButton("Save");
        btnReset = new JButton("Reset");
        JButton backBtn = new JButton("Back");

        buttonPanel.add(btnSave);
        buttonPanel.add(btnReset);
        buttonPanel.add(backBtn);

        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // ✅ SAVE BUTTON (IMPORTANT FIX)
        btnSave.addActionListener(e -> saveBook());

        // ✅ RESET BUTTON
        btnReset.addActionListener(e -> clearFields());

        // BACK BUTTON
        backBtn.addActionListener(e -> {
            new MainMenu();
            dispose();
        });

        setVisible(true);
    }

    public void saveBook() {

        if (txtId.getText().isEmpty() ||
            txtTitle.getText().isEmpty() ||
            txtAuthor.getText().isEmpty() ||
            txtPrice.getText().isEmpty() ||
            txtQuantity.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            String checkQuery = "SELECT * FROM books WHERE book_id = ?";
            PreparedStatement checkPs = con.prepareStatement(checkQuery);
            checkPs.setString(1, txtId.getText());

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Book already exists!");
                con.close();
                return;
            }

            String insertQuery = "INSERT INTO books VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertQuery);

            ps.setString(1, txtId.getText());
            ps.setString(2, txtTitle.getText());
            ps.setString(3, txtAuthor.getText());
            ps.setInt(4, Integer.parseInt(txtPrice.getText()));
            ps.setInt(5, Integer.parseInt(txtQuantity.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Book Saved Successfully!");

            // ✅ LOGGING (VERY IMPORTANT FOR ADMIN DASHBOARD)
            ActivityLogger.log("ADD BOOK", txtTitle.getText());

            con.close();

            clearFields();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error occurred!");
        }
    }

    public void clearFields() {
        txtId.setText("");
        txtTitle.setText("");
        txtAuthor.setText("");
        txtPrice.setText("");
        txtQuantity.setText("");
    }

    public static void main(String[] args) {
        new AddBookForm();
    }
}