import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Handles the SQLite connection and one-time schema creation.
 */
public class Database {

    private static final String DB_URL = "jdbc:sqlite:data/tracker.db";

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.out.println("SQLite JDBC driver not found on classpath: " + e.getMessage());
        }
    }

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    /** Creates the tables if they don't already exist. */
    public static void initialize() {
        String employees = """
            CREATE TABLE IF NOT EXISTS employees (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                full_name TEXT NOT NULL,
                department TEXT NOT NULL,
                start_date TEXT NOT NULL,
                onboarding_status TEXT NOT NULL DEFAULT 'Pending'
            );
            """;

        String assets = """
            CREATE TABLE IF NOT EXISTS assets (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                asset_tag TEXT NOT NULL UNIQUE,
                asset_type TEXT NOT NULL,
                status TEXT NOT NULL DEFAULT 'In Stock',
                assigned_employee_id INTEGER,
                FOREIGN KEY (assigned_employee_id) REFERENCES employees(id)
            );
            """;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(employees);
            stmt.execute(assets);
        } catch (SQLException e) {
            System.out.println("Failed to initialize database: " + e.getMessage());
        }
    }
}
