package bugloggersystem;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.SQLException;
/**
 * @author Andrew & Trey
 */
public class BugRepositoryList implements BugRepository{
    private final ArrayList<BugModel> cache = new ArrayList<>();
    
    public void loadFromDatabase() throws SQLException{
        try(Connection conn = DBConnection.getConnection()){
            String checkTable = "SELECT COUNT(*) FROM user_tables WHERE table_name = 'BUGREPORT'";
        }
    }
}
