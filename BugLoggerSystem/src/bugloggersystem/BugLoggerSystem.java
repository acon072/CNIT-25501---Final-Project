/*
    Program Name: BugLoggerSystem.java
    Authors: Andrew Connolly & Trey Greene
    Note: This program is a simple bug logger that allows users to log bugs and view them in a list format. 
        It uses Java Swing for the user interface and stores the bug data in a text file. 
        The program includes features such as adding new bugs, viewing existing bugs, and searching for specific bugs by keyword.
 */

package bugloggersystem;

/**
 * @author Andrew & Trey
 */
public class BugLoggerSystem {

    public static void main(String[] args) {
        BugRepo repo = new BugRepo();
        BugView view = new BugView();
        BugController controller = new BugController(repo, view);
        view.setController(controller);
    }
}