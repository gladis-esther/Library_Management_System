import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {
            // 🔥 FORCE LOAD DRIVER
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("Trying DB connection...");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/library_db",
                "root",
                "Esther@3740"
            );

            System.out.println("✅ CONNECTED SUCCESSFULLY");
            return con;

        } catch (Exception e) {
            System.out.println("❌ CONNECTION FAILED");
            e.printStackTrace();
            return null;
        }
    }
}