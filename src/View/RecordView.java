package View;

// RecordsView to display, search, sort symptoms and medications.
import Model.Medication;
import Model.Symptom;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class RecordView extends JFrame {

    private JList recordsList;
    private JTextField searchField;
    private JButton searchBtn, sortAscBtn, sortDescBtn, selectBtn, undoBtn, backBtn;
    private JComboBox typeCombo; // Symptoms or Medications
    private JLabel errorLabel;

    public RecordView() {
        setTitle("View Records");
        setSize(600, 400);
        setLayout(null);

        typeCombo = new JComboBox<>(new String[]{"Symptoms", "Medications"});
        typeCombo.setBounds(20, 20, 150, 25);
        add(typeCombo);

        searchField = new JTextField();
        searchField.setBounds(180, 20, 200, 25);
        add(searchField);

        searchBtn = new JButton("Search");
        searchBtn.setBounds(390, 20, 100, 25);
        add(searchBtn);

        sortAscBtn = new JButton("Sort Asc");
        sortAscBtn.setBounds(20, 50, 100, 25);
        add(sortAscBtn);

        sortDescBtn = new JButton("Sort Desc");
        sortDescBtn.setBounds(130, 50, 100, 25);
        add(sortDescBtn);

        recordsList = new JList<>();
        JScrollPane listScroll = new JScrollPane(recordsList);
        listScroll.setBounds(20, 80, 550, 200);
        add(listScroll);

        selectBtn = new JButton("Select for Edit/Delete");
        selectBtn.setBounds(20, 290, 200, 30);
        add(selectBtn);

        undoBtn = new JButton("Undo Last Delete");
        undoBtn.setBounds(230, 290, 150, 30);
        add(undoBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(390, 290, 100, 30);
        add(backBtn);

        errorLabel = new JLabel("");
        errorLabel.setForeground(Color.RED);
        errorLabel.setBounds(20, 330, 550, 25);
        add(errorLabel);
    }

    // Update list with symptoms or meds
    public void updateList(List items) {
        DefaultListModel model = new DefaultListModel<>();
        for (Object item : items) {
            model.addElement(item.toString());
        }
        recordsList.setModel(model);
    }

    public String getSelectedType() {
        return (String) typeCombo.getSelectedItem();
    }

    public String getSearchQuery() {
        return searchField.getText();
    }

    public int getSelectedIndex() {
        return recordsList.getSelectedIndex();
    }

    public Object getSelectedValue() {
        return recordsList.getSelectedValue();
    }

    public void setError(String msg) {
        errorLabel.setText(msg);
    }

    // Button getters
    public JButton getSearchBtn() {
        return searchBtn;
    }

    public JButton getSortAscBtn() {
        return sortAscBtn;
    }

    public JButton getSortDescBtn() {
        return sortDescBtn;
    }

    public JButton getSelectBtn() {
        return selectBtn;
    }

    public JButton getUndoBtn() {
        return undoBtn;
    }

    public JButton getBackBtn() {
        return backBtn;
    }
}
