package controller;

import javax.swing.*;
import model.BugReport;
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

        this.view.clearButton.addActionListener(e -> clearFields());
        this.view.createButton.addActionListener(e -> createBug());
        this.view.loadButton.addActionListener(e -> loadSelected());
        this.view.updateButton.addActionListener(e -> updateBug());
        this.view.deleteButton.addActionListener(e -> deleteBug());

        //Read: load everything from the database and show it.
        try {
            this.repo.loadFromDatabase();
            refreshTable();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(null, "Could not load the database: " + ex.getMessage());
        }
    }

    //Create: validate the inputs, build a new BugReport (id 0), and save it.
    public void createBug() {
        try {
            String details = this.view.detailsField.getText().trim();
            double hours = Double.parseDouble(this.view.hoursField.getText().trim());
            boolean resolved = this.view.resolvedBox.isSelected();

            if (details.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Details cannot be empty.");
                return;
            }
            if (hours <= 0) {
                JOptionPane.showMessageDialog(null, "Hours To Fix must be a positive number.");
                return;
            }

            //Put the user's input into a BugReport using its setters.
            BugReport bug = new BugReport(0, 0, false, "");
            bug.setHoursToFix(hours);
            bug.setIsResolved(resolved);
            bug.setDetails(details);

            this.repo.save(bug);

            refreshTable();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Hours To Fix must be a number, like 2.5");
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage());
        }
    }

    //Load Selected: copy the highlighted table row into the input fields.
    public void loadSelected() {
        int row = this.view.bugTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Select a row in the table first.");
            return;
        }

        int id = Integer.parseInt(this.view.tableModel.getValueAt(row, 0).toString());
        BugReport bug = this.repo.findById(id);
        if (bug == null) {
            JOptionPane.showMessageDialog(null, "That bug report no longer exists.");
            return;
        }

        //Remember which record is being edited, then fill the fields with its getters.
        this.selectedId = bug.getId();
        this.view.hoursField.setText(String.valueOf(bug.getHoursToFix()));
        this.view.detailsField.setText(bug.getDetails());
        this.view.resolvedBox.setSelected(bug.getIsResolved());
    }

    //Update: same as create, but uses the ID of the record that was loaded.
    public void updateBug() {
        if (this.selectedId == 0) {
            JOptionPane.showMessageDialog(null, "Select a row and click Load Selected first.");
            return;
        }
        try {
            String details = this.view.detailsField.getText().trim();
            double hours = Double.parseDouble(this.view.hoursField.getText().trim());
            boolean resolved = this.view.resolvedBox.isSelected();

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

            //Put the user's input into a BugReport using its setters.
            BugReport bug = new BugReport(0, 0, false, "");
            bug.setId(this.selectedId);
            bug.setHoursToFix(hours);
            bug.setIsResolved(resolved);
            bug.setDetails(details);

            this.repo.save(bug);

            refreshTable();
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Hours To Fix must be a number, like 2.5");
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage());
        }
    }

    //Delete: remove the bug report in the highlighted table row.
    public void deleteBug() {
        int row = this.view.bugTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Select a row in the table first.");
            return;
        }

        try {
            int id = Integer.parseInt(this.view.tableModel.getValueAt(row, 0).toString());

            this.repo.deleteById(id);

            refreshTable();
            clearFields();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(null, "Database error: " + ex.getMessage());
        }
    }

    //Check whether a bug report with this ID exists in the repository.
    private boolean idExists(int id) {
        for (BugReport bug : this.repo.findAll()) {
            if (bug.getId() == id) {
                return true;
            }
        }
        return false;
    }

    //Empty all of the input fields and forget the loaded record.
    private void clearFields() {
        this.selectedId = 0;
        this.view.hoursField.setText("");
        this.view.detailsField.setText("");
        this.view.resolvedBox.setSelected(false);
    }

    //Get the current bug reports and give them to the View.
    private void refreshTable() {
        this.view.showBugs(this.repo.findAll());
    }
}