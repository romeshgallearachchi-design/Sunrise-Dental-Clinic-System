
package sunrisedentalclinic;

import java.sql.Connection;
import java.sql.SQLException;
import db.DBConnection;

public class SunriseDentalClinic {

    
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("Database connected successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }
    }
}
