package Model;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class HealthManager {

    private LinkedList<Symptom> symptoms = new LinkedList<>();
    private ArrayList<Medication> medications = new ArrayList<>();
    private Queue<String> recentRecords = new LinkedList<>();
    private Stack<String> undoStack = new Stack<>();
    private ArrayList<User> users = new ArrayList<>(); // For login/register

    // Add symptom with validation
    public String addSymptom(Symptom symptom) {
        for (Symptom s : symptoms) {
            if (s.getSymptomName().equalsIgnoreCase(symptom.getSymptomName())) {
                return "Duplicate symptom name.";
            }
        }
        if (symptom.getSeriousness() < 1 || symptom.getSeriousness() > 10) {
            return "Seriousness must be between 1 and 10.";
        }
        if (!isValidDate(symptom.getDate())) {
            return "Invalid date format (YYYY-MM-DD).";
        }
        symptoms.add(symptom);
        updateRecentRecords(symptom.toString());
        return null;
    }

    // Add medication with validation
    public String addMedication(Medication med) {
        for (Medication m : medications) {
            if (m.getName().equalsIgnoreCase(med.getName())) {
                return "Duplicate medication name.";
            }
        }
        if (med.getDosage() <= 0) {
            return "Dosage must be positive.";
        }
        if (med.getYearPrescribed() < 1000 || med.getYearPrescribed() > 2025) {
            return "Year must be between 1000 and 2025.";
        }
        if (!isValidDate(med.getIntakeDate())) {
            return "Invalid intake date format (YYYY-MM-DD).";
        }
        medications.add(med);
        updateRecentRecords(med.toString());
        return null;
    }

    // User management
    public String register(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            return "Username and password cannot be empty.";
        }
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                return "Username already exists.";
            }
        }
        users.add(new User(username, password));
        return null; // Success
    }

    public boolean login(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    // Validate date
    private boolean isValidDate(String date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        try {
            sdf.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    // Update recent
    private void updateRecentRecords(String record) {
        recentRecords.add(record);
        if (recentRecords.size() > 5) {
            recentRecords.poll();
        }
    }

    // Load sample data, including default user
    public void loadSampleData() {
        // Default user
        register("admin", "password");

        // Add sample symptoms and medications if needed...
    }
}
