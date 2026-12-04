package bugloggersystem;

/**
 * @author Andrew & Trey
 */
public abstract class BugModel {
    private int id;
    private String title;
    private double hoursToFix;
    private boolean resolved;
    // overloaded constructors, getters/setters, toString()

    public BugModel(int id, String title, double hoursToFix, boolean resolved) {
        this.id = id;
        this.title = title;
        this.hoursToFix = hoursToFix;
        this.resolved = resolved;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getHoursToFix() {
        return hoursToFix;
    }

    public void setHoursToFix(double hoursToFix) {
        this.hoursToFix = hoursToFix;
    }

    public boolean isResolved() {
        return resolved;
    }

    public void setResolved(boolean resolved) {
        this.resolved = resolved;
    }
    
    public String toString() {
        return("");
    }
    
    
    // public abstract double calculateSomething();
        
}