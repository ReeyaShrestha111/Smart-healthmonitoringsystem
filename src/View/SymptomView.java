package View;

// SymptomView for logging/editing symptoms.
import Model.Symptom;
import javax.swing.*;
import java.awt.*;

public class SymptomView extends JFrame {

    private JTextField nameField, dateField, notesField;
    private JSpinner seriousnessSpinner;
    private JButton addBtn, updateBtn, deleteBtn, backBtn;
    private JLabel errorLabel;

    public SymptomView() {
        setTitle("Log Symptom");
        setSize(400, 300);
        setLayout(null); // Null layout

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 100, 25);
        add(nameLabel);
        nameField = new JTextField();
        nameField.setBounds(130, 20, 200, 25);
        add(nameField);

        JLabel seriousnessLabel = new JLabel("Seriousness (1-10):");
        seriousnessLabel.setBounds(20, 60, 100, 25);
        add(seriousnessLabel);
        seriousnessSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        seriousnessSpinner.setBounds(130, 60, 200, 25);
        add(seriousnessSpinner);

        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        dateLabel.setBounds(20, 100, 100, 25);
        add(dateLabel);
        dateField = new JTextField();
        dateField.setBounds(130, 100, 200, 25);
        add(dateField);

        JLabel notesLabel = new JLabel("Notes:");
        notesLabel.setBounds(20, 140, 100, 25);
        add(notesLabel);
        notesField = new JTextField();
        notesField.setBounds(130, 140, 200, 25);
        add(notesField);

        addBtn = new JButton("Add");
        addBtn.setBounds(20, 180, 80, 30);
        add(addBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(110, 180, 80, 30);
        add(updateBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(200, 180, 80, 30);
        add(deleteBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(290, 180, 80, 30);
        add(backBtn);

        errorLabel = new JLabel("");
        errorLabel.setForeground(Color.RED);
        errorLabel.setBounds(20, 220, 350, 25);
        add(errorLabel);
    }

    // Getters
    public String getSymptomName() {
        return nameField.getText();
    }

    public int getSeriousness() {
        return (Integer) seriousnessSpinner.getValue();
    }

    public String getDate() {
        return dateField.getText();
    }

    public String getNotes() {
        return notesField.getText();
    }

    public void setError(String msg) {
        errorLabel.setText(msg);
    }

    public JButton getAddBtn() {
        return addBtn;
    }

    public JButton getUpdateBtn() {
        return updateBtn;
    }

    public JButton getDeleteBtn() {
        return deleteBtn;
    }

    public JButton getBackBtn() {
        return backBtn;
    }

    public void clearFields() {
        nameField.setText("");
        seriousnessSpinner.setValue(1);
        dateField.setText("");
        notesField.setText("");
    }

    // For update: Populate fields
    public void populateFields(Symptom symptom) {
        nameField.setText(symptom.getSymptomName());
        seriousnessSpinner.setValue(symptom.getSeriousness());
        dateField.setText(symptom.getDate());
        notesField.setText(symptom.getNotes());
    }
}
