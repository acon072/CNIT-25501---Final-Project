package bugloggersystem;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseTest {

    public static void main(String[] args) {

        try {
            Class.forName("org.sqlite.JDBC");

            System.out.println("SQLite driver loaded!");

            try (Connection conn = DriverManager.getConnection(
                    "jdbc:sqlite:test.db")) {

                System.out.println("SQLite connected successfully!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}