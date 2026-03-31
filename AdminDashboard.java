import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AdminDashboard extends JFrame {

    JTextArea area;
    JTextField txtDeleteTitle;

    public AdminDashboard() {

        setTitle("Admin Dashboard");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 🔹 TOP LABEL
        JLabel welcomeLabel = new JLabel("Welcome Admin!", JLabel.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 22));
        add(welcomeLabel, BorderLayout.NORTH);

        // 🔹 CENTER PANEL (CLEAN GRID LAYOUT)
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(3, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton addBook = new JButton("Add Book");
        JButton viewBooks = new JButton("View Books");
        JButton deleteBook = new JButton("Delete Book");

        txtDeleteTitle = new JTextField();

        // Layout structure
        centerPanel.add(addBook);
        centerPanel.add(viewBooks);

        centerPanel.add(new JLabel("Enter Book Title:"));
        centerPanel.add(txtDeleteTitle);

        centerPanel.add(new JLabel()); // empty space
        centerPanel.add(deleteBook);

        add(centerPanel, BorderLayout.CENTER);

        // 🔹 RIGHT SIDE LOG AREA
        area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(280, 0));

        add(scroll, BorderLayout.EAST);

        // 🔹 BOTTOM PANEL
        JButton loadBtn = new JButton("View Logs");
        JButton logoutBtn = new JButton("Logout");

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(loadBtn);
        bottomPanel.add(logoutBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        // ================= ACTIONS =================

        // ➤ ADD BOOK
        addBook.addActionListener(e -> new AddBookForm());

        // ➤ VIEW BOOKS
        viewBooks.addActionListener(e -> new ViewBookForm());

        // ➤ DELETE BY TITLE
        deleteBook.addActionListener(e -> deleteBookByTitle());

        // ➤ LOAD LOGS
        loadBtn.addActionListener(e -> loadLogs());

        // ➤ LOGOUT
        logoutBtn.addActionListener(e -> {
            new StartPage();
            dispose();
        });

        setVisible(true);
    }

    // 🔥 DELETE METHOD (BY TITLE)
    private void deleteBookByTitle() {

        String title = txtDeleteTitle.getText().trim();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter book title");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this book?");

        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM books WHERE title = ?";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, title);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Book Deleted Successfully!");
                ActivityLogger.log("DELETE BOOK", title);
                txtDeleteTitle.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Book not found!");
            }

            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error deleting book");
        }
    }

    // 🔹 LOAD LOGS
    private void loadLogs() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM logs";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            StringBuilder data = new StringBuilder();

            while (rs.next()) {
                data.append(
                        rs.getString("action") + " - " +
                        rs.getString("details") + " - " +
                        rs.getString("time") + "\n"
                );
            }

            area.setText(data.toString());

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}