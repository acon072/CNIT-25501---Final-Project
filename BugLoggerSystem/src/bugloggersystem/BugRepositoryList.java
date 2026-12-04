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
        } catch (SQLException e) 
    }
    
    @Override
    public ArrayList<BugModel> findAll() { 
        
    }
    
    @Override
    public BugModel save(BugModel bug) { 
        return
    } //Insert or Update
    
    @Override
    public void deleteByID(int id) { 
    }
    
    public String[] stringifyBugs() { 
        return 
    }
}
