package view;

import controller.BugController;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import model.BugReport;

/**
 * @author Andrew & Trey
 */

public class BugView {
    //All required fields for the GUI.
    private JTextField hoursField;
    private JTextField detailsField;
    private JTextField extraDetailsField;
    private JLabel extraDetailsLabel;
    private JCheckBox resolvedBox;
    private JCheckBox criticalBox;
    private JButton clearButton;
    private JButton createButton;
    private JButton viewButton;
    private JLabel viewInfo;
    private JButton loadButton;
    private JButton updateButton;
    private JButton deleteButton;
    private DefaultTableModel tableModel;
    private JTable bugTable;
    private BugController controller;

    //Constructor that builds out the GUI elements.
    public BugView() {
        
        //Instanciate all of the required fields and text boxes.
        hoursField = new JTextField(3);
        detailsField = new JTextField(30);
        extraDetailsField = new JTextField(10);
        resolvedBox = new JCheckBox("Resolved?");
        
        criticalBox = new JCheckBox("Critical?");
        criticalBox.addActionListener(e -> controller.labelToggle());
        
        extraDetailsLabel = new JLabel("Reporting Party:");
        
        clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> controller.clearFields());
        
        createButton = new JButton("Create");
        createButton.addActionListener(e -> controller.createBug());
        
        viewButton = new JButton("View");
        viewButton.addActionListener(e -> controller.viewBug());
        
        viewInfo = new JLabel("", JLabel.CENTER);
        
        loadButton = new JButton("Load Selected");
        loadButton.addActionListener(e -> controller.loadSelected());
        
        updateButton = new JButton("Update");
        updateButton.addActionListener(e -> controller.updateBug());
        
        deleteButton = new JButton("Delete");
        deleteButton.addActionListener(e -> controller.deleteBug());

        //Instanciate the table.
        String[] columns = {"ID", "Hours To Fix", "Critical" ,"Resolved", "Details"};
        tableModel = new DefaultTableModel(columns, 0);
        bugTable = new JTable(tableModel);

        //Set the layout for the GUI.
        JFrame frame = new JFrame("Bug Logger System");
        frame.setLayout(new FlowLayout());

        //Add all of the required elements to the GUI,
        frame.add(new JLabel("Hours To Fix:"));
        frame.add(hoursField);
        frame.add(new JLabel("Details:"));
        frame.add(detailsField);
        frame.add(criticalBox);
        frame.add(extraDetailsLabel);
        frame.add(extraDetailsField);
        frame.add(resolvedBox);
        frame.add(clearButton);
        frame.add(createButton);
        frame.add(viewButton);
        frame.add(loadButton);
        frame.add(updateButton);
        frame.add(deleteButton);
        frame.add(new JScrollPane(bugTable));
        frame.add(viewInfo);

        //Configure the size, close behavior, and set to visible.
        frame.setSize(1000, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    //Fill the table with the bug reports from the repository.
    public void showBugs(ArrayList<BugReport> bugs) {
        tableModel.setRowCount(0);
        for (BugReport bug : bugs) {
            Object[] row = {bug.getId(), bug.getHoursToFix(), bug.getIsCritical(), bug.getIsResolved(), bug.getDetails()};
            tableModel.addRow(row);
        }
    }
    
    //Getters and Setters
    public void setController(BugController controller) {
        this.controller = controller;
    }
    
    public String getExtraDetailsField(){
        return extraDetailsField.getText().trim();
    }
    
    public void setExtraDetailsLabelSysStat(){
        extraDetailsLabel.setText("  System Status:");
    }
    
    public void setExtraDetailsLabelRepParty(){
        extraDetailsLabel.setText("Reporting Party:");
    }
    
    public void setViewInfo(String info){
        viewInfo.setText(info);
    }
    
    public boolean isResolvedSelected(){
        return resolvedBox.isSelected();
    }
    
    public boolean isCriticalSelected(){
        return criticalBox.isSelected();
    }
    
    public String getHoursField(){
        return hoursField.getText().trim();
    }
    
    public String getDetailsField(){
        return detailsField.getText().trim();
    }
    
    public int getBugTableRow(){
        return bugTable.getSelectedRow();
    }
    
    public String getTableModel(int row){
        return tableModel.getValueAt(row, 0).toString();
    }
    
    //Custom setter for the load button when updating entries.
    public void setUpdateFields(BugReport bug, String extraDetails){
        hoursField.setText(String.valueOf(bug.getHoursToFix()));
        detailsField.setText(bug.getDetails());
        extraDetailsField.setText(extraDetails);
        resolvedBox.setSelected(bug.getIsResolved());
        criticalBox.setSelected(bug.getIsCritical());
    }
    
    //Custom setter for clearing the input fields when an entry is entered or the clear button is pressed.
    public void clearInputFields(){
        hoursField.setText("");
        detailsField.setText("");
        extraDetailsField.setText("");
        resolvedBox.setSelected(false);
        criticalBox.setSelected(false);
        setExtraDetailsLabelRepParty();
    }
}
