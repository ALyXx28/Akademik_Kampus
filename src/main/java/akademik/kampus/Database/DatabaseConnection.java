package akademik.kampus.Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/db_akademik_kampus";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // public static void main(String[] args) {
    // DatabaseConnection db = new DatabaseConnection();
    // try (Connection conn = db.getConnection()) {
    // if (conn != null && !conn.isClosed()) {
    // System.out.println("Berhasil terhubung ke database: " + conn.getCatalog());
    // }
    // } catch (SQLException e) {
    // System.out.println("Gagal terhubung ke database!");
    // e.printStackTrace();
    // }
    // }
}