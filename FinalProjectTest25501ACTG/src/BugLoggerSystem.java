import controller.BugController;
import model.BugRepositoryList;
import view.BugView;

/**
 * @author Andrew & Trey
 */

//Set up the classes for the program to run.
public class BugLoggerSystem {
    
    //AC - Set up the program to run.
    public static void main(String[] args) {
        BugRepositoryList repo = new BugRepositoryList();
        BugView view = new BugView();
        BugController controller = new BugController(repo, view);
        //Set the controller for the view and the repo (repo may be unnessesary with code structure)
        view.setController(controller);
        repo.setController(controller);
    }
}
