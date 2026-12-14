import controller.BugController;
import model.BugRepositoryList;
import view.BugView;

/**
 *
 * @author Andrew & Trey
 */

public class BugLoggerSystem {
    public static void main(String[] args) {
        BugRepositoryList repo = new BugRepositoryList();
        BugView view = new BugView();
        BugController controller = new BugController(repo, view);
        view.setController(controller);
        repo.setController(controller);
    }
}
