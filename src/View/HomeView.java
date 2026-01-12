package View;

import javax.swing.*;
import java.awt.*;
import java.util.Queue;

// UI for home screen. Uses JFrame, panels for stats and recents.
public class HomeView extends JFrame {

    private JLabel welcomeLabel;
    private JPanel statsPanel;
    private JPanel recentPanel;
    private JButton logSymptomBtn, logMedBtn, viewRecordsBtn;

    // Constructor sets up UI.
    public HomeView() {
        setTitle("PHIS Home");
        setSize(600, 400);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Welcome label at top
        welcomeLabel = new JLabel("Welcome to PHIS – Stay Ahead of Health Risks", SwingConstants.CENTER);
        add(welcomeLabel, BorderLayout.NORTH);

        // Stats panel in center
        statsPanel = new JPanel(new GridLayout(3, 1));
        add(statsPanel, BorderLayout.CENTER);

        // Recent records panel at bottom
        recentPanel = new JPanel();
        recentPanel.setLayout(new BoxLayout(recentPanel, BoxLayout.Y_AXIS));
        add(new JScrollPane(recentPanel), BorderLayout.SOUTH);

        // Buttons on the right side (or change to SOUTH if you want them at bottom)
        JPanel buttonPanel = new JPanel();
        logSymptomBtn = new JButton("Log Symptom");
        logMedBtn = new JButton("Log Medication");
        viewRecordsBtn = new JButton("View Records");
        buttonPanel.add(logSymptomBtn);
        buttonPanel.add(logMedBtn);
        buttonPanel.add(viewRecordsBtn);
        add(buttonPanel, BorderLayout.EAST);
    }

    // Update stats – called from controller.
    public void updateStats(int totalSymptoms, double adherencePercent, int alerts) {
        statsPanel.removeAll();
        statsPanel.add(new JLabel("Total Symptoms: " + totalSymptoms));
        statsPanel.add(new JLabel("Adherence %: " + adherencePercent));
        statsPanel.add(new JLabel("Alerts: " + alerts));
        statsPanel.revalidate();
        statsPanel.repaint();
    }

    // Update recent records queue.
    public void updateRecents(Queue<String> recents) {
        recentPanel.removeAll();
        for (String rec : recents) {
            recentPanel.add(new JLabel(rec));
        }
        recentPanel.revalidate();
        recentPanel.repaint();
    }

    // Getters for buttons to attach listeners in controller.
    public JButton getLogSymptomBtn() {
        return logSymptomBtn;
    }

    public JButton getLogMedBtn() {
        return logMedBtn;
    }

    public JButton getViewRecordsBtn() {
        return viewRecordsBtn;
    }

    // Main method to run the UI
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HomeView home = new HomeView();
            home.setVisible(true);
        });
    }
}
