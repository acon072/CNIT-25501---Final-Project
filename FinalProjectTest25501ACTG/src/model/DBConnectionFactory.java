package model;

import java.sql.Connection;
import java.sql.DriverManager;
/**
 * @author Trey
 */

public class DBConnectionFactory{

    /*
    *AI was used to convert instructions from Oracle to SQLite. Otherwise the
    *instructions were followed and the structure is similar.
    */
    private static final String DB = "jdbc:sqlite:bugreports.db";

    //Load the SQLite driver.
    static{
        try{
            Class.forName("org.sqlite.JDBC");
        } catch (Exception e) {
            throw new RuntimeException("Failed to load SQLite JDBC driver", e);
        }
    }

    //Use the driver to attempt to connect to the database.
    public static Connection getConnection(){
        try{
            return DriverManager.getConnection(DB);
        } catch (Exception e) {
            throw new RuntimeException("Unable to connect to SQLite DB", e);
        }
    }
    /*
    *End of AI Assistance
    */
}
