import java.sql.*;
import java.util.Scanner;

public class Main {
    // Change DB settings here
    static final String DB_URL = "jdbc:mysql://localhost:3306/testdb"; 
    static final String USER = "root"; 
    static final String PASS = "jijju456";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Scanner sc = new Scanner(System.in)) {

            System.out.println("✅ Connected to Database!");
            int choice;

            do {
                System.out.println("\n=== MENU ===");
                System.out.println("1. Add User");
                System.out.println("2. View Users");
                System.out.println("3. Update User");
                System.out.println("4. Delete User");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> addUser(conn, sc);
                    case 2 -> viewUsers(conn);
                    case 3 -> updateUser(conn, sc);
                    case 4 -> deleteUser(conn, sc);
                    case 5 -> System.out.println("Exiting...");
                    default -> System.out.println("Invalid choice");
                }
            } while (choice != 5);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // CREATE
    private static void addUser(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        String sql = "INSERT INTO users (name, email) VALUES (?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            int rows = pstmt.executeUpdate();
            System.out.println(rows + " user(s) added!");
        }
    }

    // READ
    private static void viewUsers(Connection conn) throws SQLException {
        String sql = "SELECT * FROM users";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\nID | Name | Email");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + 
                                   rs.getString("name") + " | " + 
                                   rs.getString("email"));
            }
        }
    }

    // UPDATE
    private static void updateUser(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter User ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new email: ");
        String email = sc.nextLine();

        String sql = "UPDATE users SET email=? WHERE id=?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, email);
            pstmt.setInt(2, id);
            int rows = pstmt.executeUpdate();
            System.out.println(rows + " user(s) updated!");
        }
    }

    // DELETE
    private static void deleteUser(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter User ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM users WHERE id=?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            System.out.println(rows + " user(s) deleted!");
        }
    }
}
