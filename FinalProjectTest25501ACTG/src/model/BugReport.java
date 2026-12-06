package model;

/**
 * @author Andrew & Trey
 */
public class BugReport {
    //Data types and names represent what is in the database tabel.
    private int id;
    private double hoursToFix;
    private boolean isResolved;
    private String details;

    /*
    *Parameterized constructor.
    */
    public BugReport(int id, double hoursToFix, boolean isResolved, String details) {
        this.id = id;
        this.hoursToFix = hoursToFix;
        this.isResolved = isResolved;
        this.details = details;
    }
    
    /*
    *Getters and setters.
    */
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getHoursToFix() {
        return hoursToFix;
    }

    public void setHoursToFix(double hoursToFix) {
        this.hoursToFix = hoursToFix;
    }

    public boolean getIsResolved() {
        return isResolved;
    }

    public void setIsResolved(boolean isResolved) {
        this.isResolved = isResolved;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }
    
}
