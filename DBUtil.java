package hospital.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author junthearith
 */
public class DBUtil {
    
    private static Connection connection;
    
    private DBUtil() { }
    
    public static synchronized Connection getConnection() throws DBException {
        if (connection != null) {
            return connection;
        } 
        else {
            try {
                String url = "jdbc:mysql://localhost:3306/hospital";
                String username = "hospital_user";
                String password = "hospital";
                
                connection = DriverManager.getConnection(
                        url,username, password);
                System.out.println("Connection is successful...");
                return connection;
            } catch (SQLException e) {
                throw new DBException(e);
            }
        }
    }
    
    public static synchronized void closeConnection() throws DBException {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new DBException(e);
            } finally {
                connection = null;
            }
        }
    }
}
