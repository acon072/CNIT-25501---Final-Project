package bugloggersystem;

/**
 * @author Andrew & Trey
 */
import javax.swing.*;
import java.awt.*;

public class BugView extends JFrame {
    private JList<String> bugList;
    private DefaultListModel<String> listModel;
    private JTextField titleField, hoursField, specificField;
    private JCheckBox resolvedCheckBox;
    private JComboBox<String> typeComboBox;
    private JButton addButton, updateButton, deleteButton, clearButton;
    private JLabel statusLabel;
    private BugController controller;

    public BugView() { 
    }
    
    public void setController(BugController controller) { 
        
    }
    
    private void initComponents() { 
        
    }
    
    public void updateBugList(String[] bugStrings) { 
        
    }
    
    public void setStatusMessage(String message, boolean isError) { 
    }
    
    // Getters for each input
    public String getTitleText() { 
        return titleField.getText(); 
    }
    
    public String getHoursText() { 
        return hoursField.getText(); 
    }
    
    public String getSpecificText() { 
        return specificField.getText(); 
    }
    
    public boolean isResolvedSelected() { 
        return resolvedCheckBox.isSelected(); 
    }
    
    public String getSelectedType() { 
        return (String) typeComboBox.getSelectedItem(); 
    }
    
    public String getSelectedBugString() { 
        return bugList.getSelectedValue(); 
    }
    
    public int getSelectedBugIndex() { 
        return bugList.getSelectedIndex(); 
    }
}