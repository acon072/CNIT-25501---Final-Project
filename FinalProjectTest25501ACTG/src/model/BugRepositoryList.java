package model;

import java.util.ArrayList;
import java.sql.*;
import controller.BugController;

/**
 * @author Andrew & Trey
 */
public class BugRepositoryList implements BugRepository{
    
    
    //ArrayList of all bug reports.
    private final ArrayList<BugReport> cache = new ArrayList<>();
    private BugController controller;
    
    public BugController getController(){
        return controller;
    }
    
    public void setController(BugController controller){
        this.controller = controller;
    }
    
    //Load data from databse.
    public void loadFromDatabase(){
        try(Connection conn = DBConnectionFactory.getConnection()){
            //If database doesn't exist create the table with our 4 different fields.
            String defaultTable = "CREATE TABLE IF NOT EXISTS BugReportTable (id INTEGER PRIMARY KEY AUTOINCREMENT, hoursToFix REAL NOT NULL, isResolved BOOLEAN NOT NULL, details TEXT NOT NULL, isCritical BOOLEAN NOT NULL, systemStatus TEXT, reportingParty TEXT)";
           
            //Try statement to attempt to execute the above creation statement on the database.
            try(PreparedStatement create = conn.prepareStatement(defaultTable)){
               create.executeUpdate();
            }
           
            //Select all columns from the database table BugReportTable.
            String sqlQuery = "SELECT id, hoursToFix, isResolved, details, isCritical, systemStatus, reportingParty FROM BugReportTable";
           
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
                    String systemStatus = results.getString("systemStatus");
                    String reportingParty = results.getString("reportingParty");            
                    
                    //Instanciate a critical bug report if isCritical is true, or a standard bug report if false.
                    if(isCritical == true){
                        cache.add(new CriticalBugReport(id, hoursToFix, isResolved, details, isCritical, systemStatus));
                    }
                    else if(isCritical == false){
                        cache.add(new StandardBugReport(id, hoursToFix, isResolved, details, isCritical, reportingParty));
                    }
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
        String sqlQuery = "INSERT INTO BugReportTable (hoursToFix, isResolved, details, isCritical, systemStatus, reportingParty) VALUES (?, ?, ?, ?, ?, ?) RETURNING id";
        
        //Try to connect to the database and execute a prepared statement.
        try(Connection conn = DBConnectionFactory.getConnection();
            PreparedStatement statement = conn.prepareStatement(sqlQuery)){
                
                //Build the statement with the ? ? ? being assigned below.
                statement.setDouble(1, report.getHoursToFix());
                statement.setBoolean(2, report.getIsResolved());
                statement.setString(3, report.getDetails());
                statement.setBoolean(4, report.getIsCritical());
                
                /*
                *AI Was used to aid in the process of correctly inserting NULL values into the database for the unrelated subclass types.
                *Specifically the setNull and Types.VARCHAR snippets.
                */
                if(report instanceof CriticalBugReport){
                    CriticalBugReport critBugReport = (CriticalBugReport) report;
                    
                    statement.setString(5, critBugReport.getSystemStatus());
                    statement.setNull(6, Types.VARCHAR);
                }
                else if(report instanceof StandardBugReport){
                    StandardBugReport standBugReport = (StandardBugReport) report;
                    
                    statement.setNull(5, Types.VARCHAR);
                    statement.setString(6, standBugReport.getReportingParty());
                }
                /*
                *End of AI assist segment.
                */
                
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
        String sqlQuery = "UPDATE BugReportTable SET hoursToFix=?, isResolved=?, details=?, isCritical=?, systemStatus=?, reportingParty=? WHERE id=?";
        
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
                    statement.setNull(6, Types.VARCHAR);
                }
                else if(report instanceof StandardBugReport){
                    StandardBugReport standBugReport = (StandardBugReport) report;
                    
                    statement.setNull(5, Types.VARCHAR);
                    statement.setString(6, standBugReport.getReportingParty());
                }
                /*
                *End of AI assist segment.
                */
                
                statement.setInt(7, report.getId());
                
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
