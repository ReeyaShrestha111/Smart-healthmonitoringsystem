package View;

// MedicationView for logging or editing medications.
import Model.Medication;
import javax.swing.*;
import java.awt.*;

public class MedicationView extends JFrame {

    private JTextField nameField, dosageField, frequencyField, scheduledTimeField, intakeDateField, yearField, conditionField;
    private JCheckBox takenCheck;
    private JButton addBtn, updateBtn, deleteBtn, backBtn;
    private JLabel errorLabel;

    public MedicationView() {
        setTitle("Log Medication");
        setSize(400, 420); // Slightly increased height to accommodate error label
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); // Absolute positioning

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 100, 25);
        add(nameLabel);
        nameField = new JTextField();
        nameField.setBounds(130, 20, 200, 25);
        add(nameField);

        JLabel dosageLabel = new JLabel("Dosage (mg):");
        dosageLabel.setBounds(20, 60, 100, 25);
        add(dosageLabel);
        dosageField = new JTextField();
        dosageField.setBounds(130, 60, 200, 25);
        add(dosageField);

        JLabel freqLabel = new JLabel("Frequency:");
        freqLabel.setBounds(20, 100, 100, 25);
        add(freqLabel);
        frequencyField = new JTextField();
        frequencyField.setBounds(130, 100, 200, 25);
        add(frequencyField);

        JLabel schedLabel = new JLabel("Scheduled Time:");
        schedLabel.setBounds(20, 140, 100, 25);
        add(schedLabel);
        scheduledTimeField = new JTextField();
        scheduledTimeField.setBounds(130, 140, 200, 25);
        add(scheduledTimeField);

        JLabel dateLabel = new JLabel("Intake Date:");
        dateLabel.setBounds(20, 180, 100, 25);
        add(dateLabel);
        intakeDateField = new JTextField();
        intakeDateField.setBounds(130, 180, 200, 25);
        add(intakeDateField);

        JLabel yearLabel = new JLabel("Year Prescribed:");
        yearLabel.setBounds(20, 220, 110, 25);
        add(yearLabel);
        yearField = new JTextField();
        yearField.setBounds(130, 220, 200, 25);
        add(yearField);

        JLabel condLabel = new JLabel("Condition:");
        condLabel.setBounds(20, 260, 100, 25);
        add(condLabel);
        conditionField = new JTextField();
        conditionField.setBounds(130, 260, 200, 25);
        add(conditionField);

        JLabel takenLabel = new JLabel("Taken?");
        takenLabel.setBounds(20, 300, 100, 25);
        add(takenLabel);
        takenCheck = new JCheckBox();
        takenCheck.setBounds(130, 300, 200, 25);
        add(takenCheck);

        addBtn = new JButton("Add");
        addBtn.setBounds(20, 340, 80, 30);
        add(addBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(110, 340, 80, 30);
        add(updateBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(200, 340, 80, 30);
        add(deleteBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(290, 340, 80, 30);
        add(backBtn);

        errorLabel = new JLabel("");
        errorLabel.setForeground(Color.RED);
        errorLabel.setBounds(20, 380, 350, 25);
        add(errorLabel);
    }

    // Getters
    public String getMedicationName() {
        return nameField.getText();
    }

    public String getDosage() {
        return dosageField.getText();
    }

    public String getFrequency() {
        return frequencyField.getText();
    }

    public String getScheduledTime() {
        return scheduledTimeField.getText();
    }

    public String getIntakeDate() {
        return intakeDateField.getText();
    }

    public String getYearPrescribed() {
        return yearField.getText();
    }

    public String getCondition() {
        return conditionField.getText();
    }

    public boolean isTaken() {
        return takenCheck.isSelected();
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
        dosageField.setText("");
        frequencyField.setText("");
        scheduledTimeField.setText("");
        intakeDateField.setText("");
        yearField.setText("");
        conditionField.setText("");
        takenCheck.setSelected(false);
        errorLabel.setText("");
    }

    // For update: Populate fields
    // Note: This expects a Medication model class in your project with the shown getters.
    public void populateFields(Medication med) {
        nameField.setText(med.getName());
        dosageField.setText(String.valueOf(med.getDosage()));
        frequencyField.setText(med.getFrequency());
        scheduledTimeField.setText(med.getScheduledTime());
        intakeDateField.setText(med.getIntakeDate());
        yearField.setText(String.valueOf(med.getYearPrescribed()));
        conditionField.setText(med.getCondition());
        takenCheck.setSelected(med.isTaken());
    }

    // Optional: quick launch for testing this view standalone
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MedicationView view = new MedicationView();
            view.setVisible(true);
        });
    }
}
