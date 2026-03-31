import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateBookForm extends JFrame {

    JTextField txtId, txtTitle, txtAuthor, txtPrice, txtQuantity;
    JButton btnUpdate, btnReset;

   public UpdateBookForm() {

    setTitle("UPDATE BOOK");
    setSize(400,300);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    setLayout(new BorderLayout());

    JPanel formPanel = new JPanel(new GridLayout(5,2,10,10));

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

    JPanel buttonPanel = new JPanel();
    JButton updateBtn = new JButton("Update");
    JButton backBtn = new JButton("Back");
    buttonPanel.add(updateBtn);
    buttonPanel.add(backBtn);

    add(formPanel, BorderLayout.CENTER);
    add(buttonPanel, BorderLayout.SOUTH);

    updateBtn.addActionListener(e -> updateBook());

    backBtn.addActionListener(e -> {
        new MainMenu();
        dispose();
    });

    setVisible(true);
}

    public void updateBook() {

        String id = txtId.getText().trim();

        if(id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Book ID!");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE books SET title=?, author=?, price=?, quantity=? WHERE book_id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, txtTitle.getText());
            ps.setString(2, txtAuthor.getText());
            ps.setInt(3, Integer.parseInt(txtPrice.getText()));
            ps.setInt(4, Integer.parseInt(txtQuantity.getText()));
            ps.setString(5, id);

            int result = ps.executeUpdate();

            if(result > 0) {
                JOptionPane.showMessageDialog(this, "Book Updated Successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Book not found!");
            }

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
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
        new UpdateBookForm();
    }
}
