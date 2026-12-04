/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bugloggersystem;

/**
 *
 * @author magee
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class BugRepo {
    private ArrayList<BugModel> bugs = new ArrayList<>();
    
    public BugRepo() { 
            // connect + CREATE TABLE IF NOT EXISTS + load
    }       
    
    public boolean addBug(BugModel bug) { 
        
    }       // INSERT
    
    public void loadBugs() { 
        
    }       // SELECT
    
    public boolean updateBug(BugModel bug) { 
        
    }       // UPDATE
    
    public boolean deleteBug(int id) { 
        
    }       // DELETE
    
    public String[] stringifyBugs() { 
        return // an array
    }
}