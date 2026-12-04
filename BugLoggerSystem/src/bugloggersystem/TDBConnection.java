package bugloggersystem;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 * @author Andrew & Trey
 */
public class DBConnection {
    private static final String URL = "jdbc:sqlite:BugLogger.db";
    
    static{
        try{
            Class.forName("org.sqlite.JDBC");
        } catch (Exception e) {
            throw new RuntimeException("Failed to load SQLITE JDBC driver!", e);
          }
    }
        
    public static Connection getConnection() {
        try{
            return DriverManager.getConnection(URL);
        } catch (Exception e) {
            throw new RuntimeException("Unable to establish connection to database!", e);
          }
    }
}
