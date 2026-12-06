package model;

import java.util.ArrayList;

/**
 * @author Andrew & Trey
 */
public interface BugRepository {
    //All bug reports in an array list.
    ArrayList<BugReport> findAll();
    
    //Find a specific bug report by ID.
    BugReport findById(int id);
    
    //Create or update a bug report.
    BugReport save(BugReport report);
    
    //Delete a bug report by ID.
    void deleteById(int id);
}
