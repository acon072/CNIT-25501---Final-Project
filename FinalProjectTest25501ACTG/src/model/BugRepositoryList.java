package model;

import java.util.ArrayList;
import java.sql.*;
/**
 *
 * @author Andrew & Trey
 */
public class BugRepositoryList implements BugRepository{
    
    
    //ArrayList of all bug reports.
    private final ArrayList<BugReport> cache = new ArrayList<>();
    
    
    //Load data from databse.
    public void loadFromDatabase(){
        try(Connection conn = DBConnectionFactory.getConnection()){
            //If database doesn't exist create the table with our 4 different fields.
            String defaultTable = "CREATE TABLE IF NOT EXISTS BugReportTable (id INTEGER PRIMARY KEY AUTOINCREMENT, hoursToFix REAL NOT NULL, isResolved BOOLEAN NOT NULL, details TEXT NOT NULL)";
           
            //Try statement to attempt to execute the above creation statement on the database.
            try(PreparedStatement create = conn.prepareStatement(defaultTable)){
               create.executeUpdate();
            }
           
            //Select all columns from the database table BugReportTable.
            String sqlQuery = "SELECT id, hoursToFix, isResolved, details FROM BugReportTable";
           
            //Try statement to attempt to execute the query on the database.
            try(PreparedStatement query = conn.prepareStatement(sqlQuery);
                ResultSet results = query.executeQuery()){
           
                //Clear cache so the ArrayList is empty and is able to pull fresh from the database.
                cache.clear();
           
                while(results.next()){
                    //Collect results from the database row.
                    int id = results.getInt("id");
                    double hoursToFix = results.getDouble("hoursToFix");
                    boolean isResolved = results.getBoolean("isResolved");
                    String details = results.getString("details");
                    
                    /*If-else statement to convert isResolved from an INT in the SQL table to a boolean within the Java program.
                    boolean isResolved;
                    if(isResolvedInt == 0) isResolved = false;
                    else isResolved = true;
                    */
                    
                    //Instantiate a BugReport object and add it to the ArrayList of BugReports in the repo.
                    cache.add(new BugReport(id, hoursToFix, isResolved, details));
                }
                
            }   
          //Catch for the SQLExceptions that could occur within each try block.  
        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialize or load the database.", e);
        }
    }
    
    
    //Insert into database.
    private BugReport insert(BugReport report){
        //Build the SQL insert statement.
        String sqlQuery = "INSERT INTO BugReportTable (hoursToFix, isResolved, details) VALUES (?, ?, ?) RETURNING id";
        
        //Try to connect to the database and execute a prepared statement.
        try(Connection conn = DBConnectionFactory.getConnection();
            PreparedStatement statement = conn.prepareStatement(sqlQuery)){
                
                //Build the statement with the ? ? ? being assigned below.
                statement.setDouble(1, report.getHoursToFix());
                statement.setBoolean(2, report.getIsResolved());
                statement.setString(3, report.getDetails());
                
                //Try to get the id from the SQL table.
                try(ResultSet result = statement.executeQuery()){
                    if(result.next()){
                        report.setId(result.getInt("id"));
                    }
                }
                
                //Add report to the cache.
                cache.add(report);
                
        //Catch for the SQLExceptions that could occur within each try block.      
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert Bug Report into database.", e);
        }
        //Return the BugReport.
        return report;
    }
    
    
    private BugReport update(BugReport report){
        //Build the SQL update statement.
        String sqlQuery = "UPDATE BugReportTable SET hoursToFix=?, isResolved=?, details=? WHERE id=?";
        
        try(Connection conn = DBConnectionFactory.getConnection();
            PreparedStatement statement = conn.prepareStatement(sqlQuery)){
            
                statement.setDouble(1, report.getHoursToFix());
                statement.setBoolean(2, report.getIsResolved());
                statement.setString(3, report.getDetails());
                statement.setInt(4, report.getId());
                
                statement.executeUpdate();
                
                cache.removeIf(d -> d.getId() == report.getId());
                cache.add(report);
        
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update Bug Report in the database.", e);
        }
        
        return report;
    }
    
    /*
    *Overridden methods from BugRepository interface.
    */
    @Override
    public ArrayList<BugReport> findAll(){
        //Instanciate ArrayList of BugReports.
        ArrayList<BugReport> allBugs = new ArrayList<>();

        allBugs.addAll(cache);

        //Return the ArrayList of BugReports.
        return allBugs;
    }
    
    @Override
    public BugReport findById(int id){
        for (BugReport b : cache) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;    
    }
    
    @Override
    public BugReport save(BugReport report){
        if(report.getId() == 0){
            return insert(report);
        }
        return update(report);
    }
    
    @Override
    public void deleteById(int id){
        //Build the SQL delete statement.
        String sqlQuery = "DELETE FROM BugReportTable WHERE id=?";
        
        try(Connection conn = DBConnectionFactory.getConnection();
            PreparedStatement statement = conn.prepareStatement(sqlQuery)){
            
            statement.setInt(1, id);
            statement.executeUpdate();
            
            cache.removeIf(d -> d.getId() == id);
            
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete Bug Report from the database.", e);
        }
    }
    
}
