package model;

/**
 * @author Andrew & Trey
 */
public class CriticalBugReport extends BugReport{
    private String systemStatus;
    
    public CriticalBugReport(int id, double hoursToFix, boolean isResolved, String details, boolean isCritical, String systemStatus){
        super(id, hoursToFix, isResolved, details, isCritical);
        this.systemStatus = systemStatus;
    }
    
    public String getSystemStatus(){
        return systemStatus;
    }
    
    public void setSystemStatus(String systemStatus){
        this.systemStatus = systemStatus;
    }
    
    @Override
    public String toString(){
        String reportStringified = "ID: " + this.getId() + " - Hours to Fix: " + this.getHoursToFix() + " - Issue Resolved: " + this.getIsResolved() + " - Issue Critical: " + this.getIsCritical() + " - System Status: " + this.getSystemStatus() + " - Details: " + this.getDetails();
        return reportStringified;
    }
}
