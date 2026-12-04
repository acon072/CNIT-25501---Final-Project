package bugloggersystem;
import java.util.ArrayList;
/**
 * @author Andrew & Trey
 */
public interface BugRepository {
    //Return all reported bugs.
    ArrayList<BugModel> findAll();
    
    //Find a bug report by the ID.
    BugModel findByID();
    
    //Insert or update a bug report.
    BugModel save(BugModel bug);
    
    //Delete a bug report by the ID.
    void deleteByID(int bugID);
}
