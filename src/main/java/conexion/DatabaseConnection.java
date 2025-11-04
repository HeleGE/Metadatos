package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    public static Connection getConnection(String ruta) {
        try {
            return DriverManager.getConnection("jdbc:sqlite:" + ruta);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
