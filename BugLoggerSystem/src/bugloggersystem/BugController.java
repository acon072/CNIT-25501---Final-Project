package bugloggersystem;

/**
 * @author Andrew & Trey
 */
import java.sql.SQLException;
import javax.swing.JOptionPane;   // only if the controller shows the error dialogs

public class BugController {
    private BugRepo repo;
    private BugView view;

    public BugController(BugRepo repo, BugView view) { 
        this.repo = repo;
        this.view = view;

        this.view.updateBugList(this.repo.stringifyBugs());
    }
    
    public void handleAddClick() { 
    }
    
    public void handleUpdateClick() { 
    }
    
    public void handleDeleteClick() { 
    }
    
    public void handleClearClick() { 
    }
}