package controller;

import javax.swing.*;
import model.BugReport;
import model.CriticalBugReport;
import model.StandardBugReport;
import model.BugRepositoryList;
import view.BugView;

/**
 * @author Andrew & Trey
 */
public class BugController {
    private BugRepositoryList repo;
    private BugView view;
    private int selectedId;

    public BugController(BugRepositoryList repo, BugView view) {
        this.repo = repo;
        this.view = view;
        this.selectedId = 0;

        //Read: load everything from the database and show it.
        try {
            this.repo.loadFromDatabase();
            refreshTable();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(null, "Could not load the database: " + ex.getMessage());
        }
    }

    //AC - Create: validate the inputs, build a new BugReport (id 0), and save it.
    public void createBug() {
        try {
            String details = this.view.getDetailsField();
            double hours = Double.parseDouble(this.view.getHoursField());
            boolean resolved = this.view.isResolvedSelected();
            boolean critical = this.view.isCriticalSelected();
            String extraDetails = this.view.getExtraDetailsField();

            if (details.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Details cannot be empty.");
                return;
            }
            if (hours <= 0) {
                JOptionPane.showMessageDialog(null, "Hours To Fix must be a positive number.");
                return;
            }

            if(critical == true){
                CriticalBugReport critBug = new CriticalBugReport(0, hours, resolved, details, critical, extraDetails);
                this.repo.save(critBug);
            }
            else if(critical == false){
                StandardBugReport standBug = new StandardBugReport(0, hours, resolved, details, critical, extraDetails);
                this.repo.save(standBug);
            }

            refreshTable();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Hours To Fix must be a number, like 2.5");
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage());
        }
    }
    
    //TG - View bug allows for the full details to be read in a bigger text box.
    public void viewBug(){
        int row = this.view.getBugTableRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Select a row in the table first.");
            return;
        }

        int id = Integer.parseInt(this.view.getTableModel(row));
        BugReport bug = this.repo.findById(id);
        if (bug == null) {
            JOptionPane.showMessageDialog(null, "That bug report no longer exists.");
            return;
        }

        //Remember which record is being edited, then fill the fields with its getters.
        this.selectedId = bug.getId();
        this.view.setViewInfo(bug.toString());
    }

    //AC - Load Selected: copy the highlighted table row into the input fields.
    public void loadSelected() {
        int row = this.view.getBugTableRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Select a row in the table first.");
            return;
        }

        int id = Integer.parseInt(this.view.getTableModel(row));
        BugReport bug = this.repo.findById(id);
        if (bug == null) {
            JOptionPane.showMessageDialog(null, "That bug report no longer exists.");
            return;
        }

        //Remember which record is being edited, then fill the fields with its getters.
        this.selectedId = bug.getId();
        if(bug.getIsCritical() == true){
            CriticalBugReport critBug = (CriticalBugReport) bug;
            String extraDetails = critBug.getSystemStatus();
            this.view.setUpdateFields(bug, extraDetails);
            this.view.setExtraDetailsLabelSysStat();
        }
        else if(bug.getIsCritical() == false){
            StandardBugReport standBug = (StandardBugReport) bug;
            String extraDetails = standBug.getReportingParty();
            this.view.setUpdateFields(bug, extraDetails);
            this.view.setExtraDetailsLabelRepParty();
        }

    }

    //AC - Update: same as create, but uses the ID of the record that was loaded.
    public void updateBug() {
        if (this.selectedId == 0) {
            JOptionPane.showMessageDialog(null, "Select a row and click Load Selected first.");
            return;
        }
        try {
            String details = this.view.getDetailsField();
            double hours = Double.parseDouble(this.view.getHoursField());
            boolean resolved = this.view.isResolvedSelected();
            boolean critical = this.view.isCriticalSelected();
            String extraDetails = this.view.getExtraDetailsField();

            if (details.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Details cannot be empty.");
                return;
            }
            if (hours <= 0) {
                JOptionPane.showMessageDialog(null, "Hours To Fix must be a positive number.");
                return;
            }
            if (!idExists(this.selectedId)) {
                JOptionPane.showMessageDialog(null, "That bug report no longer exists.");
                return;
            }

            if(critical == true){
                CriticalBugReport critBug = new CriticalBugReport(this.selectedId, hours, resolved, details, critical, extraDetails);
                this.repo.save(critBug);
            }
            else if(critical == false){
                StandardBugReport standBug = new StandardBugReport(this.selectedId, hours, resolved, details, critical, extraDetails);
                this.repo.save(standBug);
            }

            refreshTable();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Hours To Fix must be a number, like 2.5");
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage());
        }
    }

    //AC - Delete: remove the bug report in the highlighted table row.
    public void deleteBug() {
        int row = this.view.getBugTableRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Select a row in the table first.");
            return;
        }

        try {
            int id = Integer.parseInt(this.view.getTableModel(row));

            this.repo.deleteById(id);

            refreshTable();
            clearFields();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage());
        }
    }

    //AC - Check whether a bug report with this ID exists in the repository.
    private boolean idExists(int id) {
        for (BugReport bug : this.repo.findAll()) {
            if (bug.getId() == id) {
                return true;
            }
        }
        return false;
    }

    //AC - Empty all of the input fields and forget the loaded record.
    public void clearFields() {
        this.selectedId = 0;
        this.view.clearInputFields();
    }

    //AC - Get the current bug reports and give them to the View.
    private void refreshTable() {
        this.view.showBugs(this.repo.findAll());
    }
    
    //TG - Toggle the label for the 'Critical?' checkbox.
    public void labelToggle(){
        //If it is selected, label set to "System status", if not selected,
        //the label is set to "Reporting party".
        boolean critical = this.view.isCriticalSelected();
        if(critical == true){
            this.view.setExtraDetailsLabelSysStat();
        }
        else if(critical == false){
            this.view.setExtraDetailsLabelRepParty();
        }
    }
}