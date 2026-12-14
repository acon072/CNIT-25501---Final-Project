package model;

/**
 * @author Andrew & Trey
 */
public class StandardBugReport extends BugReport{
    private String reportingParty;
    
    public StandardBugReport(int id, double hoursToFix, boolean isResolved, String details, boolean isCritical, String reportingParty){
        super(id, hoursToFix, isResolved, details, isCritical);
        this.reportingParty = reportingParty;
    }
    
    public String getReportingParty(){
        return reportingParty;
    }
    
    public void setReportingParty(int numOfUsersEffected){
        this.reportingParty = reportingParty;
    }
    
    @Override
    public String toString(){
        String reportStringified = "ID: " + this.getId() + " - Hours to Fix: " + this.getHoursToFix() + " - Issue Resolved: " + this.getIsResolved() + " - Issue Critical: " + this.getIsCritical() + " - Reporting Party: " + this.getReportingParty() + " - Details: " + this.getDetails();;
        return reportStringified;
    }
}
