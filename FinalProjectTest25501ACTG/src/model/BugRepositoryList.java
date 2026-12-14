package model;

import java.util.ArrayList;
import java.sql.*;
import controller.BugController;

/**
 * @author Andrew & Trey
 */
public class BugRepositoryList implements BugRepository{
    
    
    //TG - ArrayList of all bug reports.
    private final ArrayList<BugReport> cache = new ArrayList<>();
    private BugController controller;
    
    //TG - Get the controller (may be unnessesary)
    public BugController getController(){
        return controller;
    }
    
    //TG - Set the controller (may be unnessesary)
    public void setController(BugController controller){
        this.controller = controller;
    }
    
    //TG - Load data from databse.
    public void loadFromDatabase(){
        try(Connection conn = DBConnectionFactory.getConnection()){
            //If database doesn't exist create the table with our 4 different fields.
            String defaultTable = "CREATE TABLE IF NOT EXISTS BugReportTable (id INTEGER PRIMARY KEY AUTOINCREMENT, hoursToFix REAL NOT NULL, isResolved BOOLEAN NOT NULL, details TEXT NOT NULL, isCritical BOOLEAN NOT NULL, extraDetails TEXT)";
           
            //Try statement to attempt to execute the above creation statement on the database.
            try(PreparedStatement create = conn.prepareStatement(defaultTable)){
               create.executeUpdate();
            }
           
            //Select all columns from the database table BugReportTable.
            String sqlQuery = "SELECT id, hoursToFix, isResolved, details, isCritical, extraDetails FROM BugReportTable";
           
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
                    boolean isCritical = results.getBoolean("isCritical");
                    String extraDetails = results.getString("extraDetails");            
                    
                    //Instanciate a critical bug report if isCritical is true, or a standard bug report if false.
                    if(isCritical == true){
                        cache.add(new CriticalBugReport(id, hoursToFix, isResolved, details, isCritical, extraDetails));
                    }
                    else if(isCritical == false){
                        cache.add(new StandardBugReport(id, hoursToFix, isResolved, details, isCritical, extraDetails));
                    }
                }
                
            }   
          //Catch for the SQLExceptions that could occur within each try block.  
        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialize or load the database.", e);
        }
    }
    
    
    //TG - Insert into database, creates a new entry with supplied information.
    private BugReport insert(BugReport report){
        //Build the SQL insert statement.
        String sqlQuery = "INSERT INTO BugReportTable (hoursToFix, isResolved, details, isCritical, extraDetails) VALUES (?, ?, ?, ?, ?) RETURNING id";
        
        //Try to connect to the database and execute a prepared statement.
        try(Connection conn = DBConnectionFactory.getConnection();
            PreparedStatement statement = conn.prepareStatement(sqlQuery)){
                
                //Build the statement with the ? ? ? being assigned below.
                statement.setDouble(1, report.getHoursToFix());
                statement.setBoolean(2, report.getIsResolved());
                statement.setString(3, report.getDetails());
                statement.setBoolean(4, report.getIsCritical());
                
                if(report instanceof CriticalBugReport){
                    CriticalBugReport critBugReport = (CriticalBugReport) report;   
                    statement.setString(5, critBugReport.getSystemStatus());
                }
                else if(report instanceof StandardBugReport){
                    StandardBugReport standBugReport = (StandardBugReport) report;
                    statement.setString(5, standBugReport.getReportingParty());
                }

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
    
    //TG - Update method, updates a database entry with new information.
    private BugReport update(BugReport report){
        //Build the SQL update statement.
        String sqlQuery = "UPDATE BugReportTable SET hoursToFix=?, isResolved=?, details=?, isCritical=?, extraDetails=? WHERE id=?";
        
        try(Connection conn = DBConnectionFactory.getConnection();
            PreparedStatement statement = conn.prepareStatement(sqlQuery)){
            
                statement.setDouble(1, report.getHoursToFix());
                statement.setBoolean(2, report.getIsResolved());
                statement.setString(3, report.getDetails());
                statement.setBoolean(4, report.getIsCritical());
                
                /*
                *AI Was used to aid in the process of correctly inserting NULL values into the database for the unrelated subclass types.
                *Specifically the setNull, and Types.VARCHAR snippets.
                */
                if(report instanceof CriticalBugReport){
                    CriticalBugReport critBugReport = (CriticalBugReport) report;
                    statement.setString(5, critBugReport.getSystemStatus());
                }
                else if(report instanceof StandardBugReport){
                    StandardBugReport standBugReport = (StandardBugReport) report;
                    statement.setString(5, standBugReport.getReportingParty());
                }
                /*
                *End of AI assist segment.
                */
                
                statement.setInt(6, report.getId());
                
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
    
    //TG - Method for finding all bugs in arraylist form.
    @Override
    public ArrayList<BugReport> findAll(){
        //Instanciate ArrayList of BugReports.
        ArrayList<BugReport> allBugs = new ArrayList<>();

        allBugs.addAll(cache);

        //Return the ArrayList of BugReports.
        return allBugs;
    }
    
    //AC - Method for finding by ID.
    @Override
    public BugReport findById(int id){
        for (BugReport b : cache) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;    
    }
    
    //TG - Method for saving an entry. 
    @Override
    public BugReport save(BugReport report){
        if(report.getId() == 0){
            //If no ID, then save a new entry.
            return insert(report);
        }
        //If entry has an ID, update instead of insert.
        return update(report);
    }
    
    //TG - Method for deleting an entry with a provided ID.
    @Override
    public void deleteById(int id){
        //Build the SQL delete statement.
        String sqlQuery = "DELETE FROM BugReportTable WHERE id=?";
        
        try(Connection conn = DBConnectionFactory.getConnection();
            PreparedStatement statement = conn.prepareStatement(sqlQuery)){
            
            statement.setInt(1, id);
            statement.executeUpdate();
            
            //Remove the deleted entry from the cache.
            cache.removeIf(d -> d.getId() == id);
            
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete Bug Report from the database.", e);
        }
    }
    
}
