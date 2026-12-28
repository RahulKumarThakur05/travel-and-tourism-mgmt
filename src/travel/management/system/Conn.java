/*
 * Database connection for the original local-development Swing project.
 */
package travel.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conn {
    Connection c;
    Statement s;

    /**
     * Set TMS_DB_URL, TMS_DB_USER and TMS_DB_PASSWORD in the environment.
     * The default URL matches Database.txt. Never commit real credentials.
     */
    static Connection open() throws SQLException {
        return DriverManager.getConnection(
                setting("TMS_DB_URL", "jdbc:mysql://localhost:3306/tms8"),
                setting("TMS_DB_USER", "root"),
                setting("TMS_DB_PASSWORD", ""));
    }

    static String setting(String name, String fallback) {
        String value = System.getenv(name);
        return value == null ? fallback : value;
    }

    public Conn() {
        try {
            c = open();
            s = c.createStatement();
        } catch (SQLException e) {
            if (c != null) {
                try {
                    c.close();
                } catch (SQLException ignored) {
                    // Preserve the original connection failure.
                }
            }
            c = null;
            s = null;
            System.err.println("Could not connect to the travel database. Check local settings and the JDBC driver.");
        }
    }
}
