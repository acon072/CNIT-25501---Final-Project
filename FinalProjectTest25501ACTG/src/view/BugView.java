package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import model.BugReport;

/**
 * @author Andrew & Trey
 */
public class BugView {
    public JTextField hoursField;
    public JTextField detailsField;
    public JCheckBox resolvedBox;
    public JButton clearButton;
    public JButton createButton;
    public JButton loadButton;
    public JButton updateButton;
    public JButton deleteButton;
    public DefaultTableModel tableModel;
    public JTable bugTable;

    public BugView() {
        hoursField = new JTextField(8);
        detailsField = new JTextField(30);
        resolvedBox = new JCheckBox("Resolved");
        clearButton = new JButton("Clear");
        createButton = new JButton("Create");
        loadButton = new JButton("Load Selected");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");

        String[] columns = {"ID", "Hours To Fix", "Resolved", "Details"};
        tableModel = new DefaultTableModel(columns, 0);
        bugTable = new JTable(tableModel);

        JFrame frame = new JFrame("Bug Logger System");
        frame.setLayout(new FlowLayout());

        frame.add(new JLabel("Hours To Fix:"));
        frame.add(hoursField);
        frame.add(new JLabel("Details:"));
        frame.add(detailsField);
        frame.add(resolvedBox);
        frame.add(clearButton);
        frame.add(createButton);
        frame.add(loadButton);
        frame.add(updateButton);
        frame.add(deleteButton);
        frame.add(new JScrollPane(bugTable));

        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    //Fill the table with the bug reports from the repository.
    public void showBugs(ArrayList<BugReport> bugs) {
        tableModel.setRowCount(0);
        for (BugReport bug : bugs) {
            Object[] row = {bug.getId(), bug.getHoursToFix(), bug.getIsResolved(), bug.getDetails()};
            tableModel.addRow(row);
        }
    }
}
