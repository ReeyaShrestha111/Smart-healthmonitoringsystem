package Controller;

import Model.User;
import Model.HealthManager;
import Model.Medication;
import Model.Symptom;
import View.HomeView;
import View.LoginView;
import View.MedicationView;
import View.RecordView;
import View.RegisterView;
import View.SymptomView;
    
import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class MainController {
    private HealthManager manager;
    
    // Views
    private LoginView loginView;
    private RegisterView registerView;
    private HomeView homeView;
    private SymptomView symptomView;
    private MedicationView medicationView;
    private    RecordView recordsView;
    
    // Selection indices for edit/delete
    private int selectedSymptomIndex = -1;
    private int selectedMedicationIndex = -1;

    public MainController() {
        // Initialize model and load sample data (includes default user: admin/password)
        manager = new HealthManager();
        manager.loadSampleData();

        // Initialize all views
        loginView = new LoginView();
        registerView = new RegisterView();
        homeView = new HomeView();
        symptomView = new SymptomView();
        medicationView = new MedicationView();
        recordsView = new RecordView();

        // Setup listeners for LoginView
        loginView.getLoginBtn().addActionListener(e -> performLogin());
        loginView.getRegisterBtn().addActionListener(e -> showRegisterView());

        // Setup listeners for RegisterView
        registerView.getRegisterBtn().addActionListener(e -> performRegister());
        registerView.getBackBtn().addActionListener(e -> showLoginView());

        // Home screen navigation
        homeView.getLogSymptomBtn().addActionListener(e -> {
            selectedSymptomIndex = -1;
            symptomView.clearFields();
            symptomView.setError("");
            symptomView.setVisible(true);
        });

        HomeView.getLogMedicineBtn().addActionListener(e -> {
            selectedMedicationIndex = -1;
            medicationView.clearFields();
            medicationView.setError("");
            medicationView.setVisible(true);
        });

        homeView.getViewRecordsBtn().addActionListener(e -> {
            updateRecordsList();
            recordsView.setVisible(true);
        });

        // Symptom form actions
        symptomView.getAddBtn().addActionListener(e -> addOrUpdateSymptom(false));
        symptomView.getUpdateBtn().addActionListener(e -> addOrUpdateSymptom(true));
        symptomView.getDeleteBtn().addActionListener(e -> deleteSymptom());
        symptomView.getBackBtn().addActionListener(e -> symptomView.setVisible(false));

        // Medication form actions
        medicationView.getAddBtn().addActionListener(e -> addOrUpdateMedication(false));
        medicationView.getUpdateBtn().addActionListener(e -> addOrUpdateMedication(true));
        medicationView.getDeleteBtn().addActionListener(e -> deleteMedication());
        medicationView.getBackBtn().addActionListener(e -> medicationView.setVisible(false));

        // Records view actions
        recordsView.getSearchBtn().addActionListener(e -> performSearch());
        recordsView.getSortAscBtn().addActionListener(e -> performSort(true));
        recordsView.getSortDescBtn().addActionListener(e -> performSort(false));
        recordsView.getSelectBtn().addActionListener(e -> selectForEdit());
        recordsView.getUndoBtn().addActionListener(e -> {
            manager.undoDelete();
            updateRecordsList();
            updateHomeStats();
        });
        recordsView.getBackBtn().addActionListener(e -> recordsView.setVisible(false));

        // Start the application with login screen
        loginView.setVisible(true);
    }

    // Login handling
    private void performLogin() {
        String username = loginView.getUsername().trim();
        String password = loginView.getPassword();

        if (username.isEmpty() || password.isEmpty()) {
            loginView.setError("Username and password cannot be empty.");
            return;
        }

        if (manager.login(username, password)) {
            loginView.setVisible(false);
            updateHomeStats();
            homeView.setVisible(true);
        } else {
            loginView.setError("Invalid username or password.");
        }
    }

    // Registration handling
    private void performRegister() {
        String username = registerView.getUsername().trim();
        String password = registerView.getPassword();
        String confirm = registerView.getConfirmPassword();

        if (username.isEmpty() || password.isEmpty()) {
            registerView.setError("Username and password cannot be empty.");
            return;
        }

        if (!password.equals(confirm)) {
            registerView.setError("Passwords do not match.");
            return;
        }

        String error = manager.register(username, password);
        if (error != null) {
            registerView.setError(error);
        } else {
            registerView.setError("Registration successful! Please log in.");
            registerView.clearFields();
            registerView.setVisible(false);
            loginView.clearFields();
            loginView.setError("");
            loginView.setVisible(true);
        }
    }

    // Navigation helpers
    private void showRegisterView() {
        loginView.setVisible(false);
        registerView.clearFields();
        registerView.setError("");
        registerView.setVisible(true);
    }

    private void showLoginView() {
        registerView.setVisible(false);
        loginView.clearFields();
        loginView.setError("");
        loginView.setVisible(true);
    }

    // Symptom CRUD
    private void addOrUpdateSymptom(boolean isUpdate) {
        String name = symptomView.getSymptomName().trim();
        int seriousness = symptomView.getSeriousness();
        String date = symptomView.getDate().trim();
        String notes = symptomView.getNotes();

        if (name.isEmpty() || date.isEmpty()) {
            symptomView.setError("Name and date cannot be empty.");
            return;
        }

        Symptom symptom = new Symptom(name, seriousness, date, notes);
        String error = isUpdate ? null : manager.addSymptom(symptom);

        if (error != null) {
            symptomView.setError(error);
            return;
        }

        if (isUpdate && selectedSymptomIndex >= 0) {
            manager.updateSymptom(selectedSymptomIndex, symptom);
        }

        symptomView.clearFields();
        symptomView.setError("Success!");
        updateHomeStats();
        updateRecordsList();
    }

    private void deleteSymptom() {
        if (selectedSymptomIndex >= 0) {
            manager.deleteSymptom(selectedSymptomIndex);
            symptomView.setError("Symptom deleted!");
            symptomView.clearFields();
            selectedSymptomIndex = -1;
            updateHomeStats();
            updateRecordsList();
        } else {
            symptomView.setError("Please select a symptom from Records first.");
        }
    }

    // Medication CRUD
    private void addOrUpdateMedication(boolean isUpdate) {
        String name = medicationView.getName().trim();
        int dosage = medicationView.getDosage();
        String frequency = medicationView.getFrequency();
        String scheduledTime = medicationView.getScheduledTime();
        String intakeDate = medicationView.getIntakeDate().trim();
        String yearStr = medicationView.getYearPrescribed();
        String condition = medicationView.getCondition();
        boolean taken = medicationView.isTaken();

        if (name.isEmpty() || intakeDate.isEmpty() || yearStr.isEmpty()) {
            medicationView.setError("Name, intake date, and year are required.");
            return;
        }

        int yearPrescribed;
        try {
            yearPrescribed = Integer.parseInt(yearStr);
        } catch (NumberFormatException ex) {
            medicationView.setError("Year must be a valid number.");
            return;
        }

        Medication med = new Medication(name, dosage, frequency, scheduledTime, intakeDate, yearPrescribed, condition, taken);
        String error = isUpdate ? null : manager.addMedication(med);

        if (error != null) {
            medicationView.setError(error);
            return;
        }

        if (isUpdate && selectedMedicationIndex >= 0) {
            manager.updateMedication(selectedMedicationIndex, med);
        }

        medicationView.clearFields();
        medicationView.setError("Success!");
        updateHomeStats();
        updateRecordsList();
    }

    private void deleteMedication() {
        if (selectedMedicationIndex >= 0) {
            manager.deleteMedication(selectedMedicationIndex);
            medicationView.setError("Medication deleted!");
            medicationView.clearFields();
            selectedMedicationIndex = -1;
            updateHomeStats();
            updateRecordsList();
        } else {
            medicationView.setError("Please select a medication from Records first.");
        }
    }

    // Records view helpers
    private void updateRecordsList() {
        String type = recordsView.getSelectedType();
        if ("Symptoms".equals(type)) {
            recordsView.updateList(manager.getSymptoms());
        } else {
            recordsView.updateList(manager.getMedications());
        }
    }

    private void performSearch() {
        String query = recordsView.getSearchQuery().trim();
        String type = recordsView.getSelectedType();

        if (query.isEmpty()) {
            updateRecordsList();
            return;
        }

        if ("Symptoms".equals(type)) {
            List results = manager.searchSymptomsByName(query);
            recordsView.updateList(results);
        } else {
            try {
                int year = Integer.parseInt(query);
                List results = manager.searchMedicationsByYear(year);
                recordsView.updateList(results);
            } catch (NumberFormatException ex) {
                recordsView.setError("For medication search, enter a valid year.");
            }
        }
    }

    private void performSort(boolean ascending) {
        String type = recordsView.getSelectedType();
        if ("Symptoms".equals(type)) {
            manager.sortSymptomsByDate(ascending);
        } else {
            manager.sortMedicationsByYear(ascending);
        }
        updateRecordsList();
    }

    private void selectForEdit() {
        int index = recordsView.getSelectedIndex();
        if (index < 0) {
            recordsView.setError("Please select an item from the list.");
            return;
        }

        String type = recordsView.getSelectedType();
        recordsView.setVisible(false);

        if ("Symptoms".equals(type)) {
            selectedSymptomIndex = index;
            Symptom selected = manager.getSymptoms().get(index);
            symptomView.populateFields(selected);
            symptomView.setError("");
            symptomView.setVisible(true);
        } else {
            selectedMedicationIndex = index;
            Medication selected = manager.getMedications().get(index);
            medicationView.populateFields(selected);
            medicationView.setError("");
            medicationView.setVisible(true);
        }
    }

    // Dashboard stats
    private void updateHomeStats() {
        int totalSymptoms = manager.getSymptoms().size();
        double adherencePercent = calculateAdherence();
        int alerts = calculateAlerts();
        double avgSeriousness = calculateAvgSeriousness();
        int medsPerCondition = calculateMedsPerCondition();

        homeView.updateStats(totalSymptoms, adherencePercent, alerts, avgSeriousness, medsPerCondition);
        homeView.updateRecents(manager.getRecentRecords());
    }

    private double calculateAdherence() {
        if (manager.getMedications().isEmpty()) return 0.0;
        long takenCount = manager.getMedications().stream().filter(Medication::isTaken).count();
        return Math.round((double) takenCount / manager.getMedications().size() * 10000.0) / 100.0;
    }

    private int calculateAlerts() {
        LocalDate today = LocalDate.now();
        return (int) manager.getMedications().stream()
                .filter(m -> !m.isTaken() && 
                     LocalDate.parse(m.getIntakeDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd")).isBefore(today))
                .count();
    }

    private double calculateAvgSeriousness() {
        if (manager.getSymptoms().isEmpty()) return 0.0;
        return Math.round(manager.getSymptoms().stream()
                .mapToInt(Symptom::getSeriousness)
                .average()
                .getAsDouble() * 100.0) / 100.0;
    }

    private int calculateMedsPerCondition() {
        if (manager.getMedications().isEmpty()) return 0;
        long uniqueConditions = manager.getMedications().stream()
                .map(Medication::getCondition)
                .distinct()
                .count();
        return (int) (manager.getMedications().size() / uniqueConditions);
    }

    // Main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new MainController();
        });
    }
}
