package Model;

public class Medication {

    private String name;
    private int dosage;
    private String frequency;
    private String scheduledTime;
    private String intakeDate;
    private int yearPrescribed;
    private String condition;
    private boolean taken;

    public Medication(String name, int dosage, String frequency, String scheduledTime, String intakeDate, int yearPrescribed, String condition, boolean taken) {
        this.name = name;
        this.dosage = dosage;
        this.frequency = frequency;
        this.scheduledTime = scheduledTime;
        this.intakeDate = intakeDate;
        this.yearPrescribed = yearPrescribed;
        this.condition = condition;
        this.taken = taken;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDosage() {
        return dosage;
    }

    public void setDosage(int dosage) {
        this.dosage = dosage;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    public String getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(String scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public String getIntakeDate() {
        return intakeDate;
    }

    public void setIntakeDate(String intakeDate) {
        this.intakeDate = intakeDate;
    }

    public int getYearPrescribed() {
        return yearPrescribed;
    }

    public void setYearPrescribed(int yearPrescribed) {
        this.yearPrescribed = yearPrescribed;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public boolean isTaken() {
        return taken;
    }

    public void setTaken(boolean taken) {
        this.taken = taken;
    }

    @Override
    public String toString() {
        return "Medicine: " + name + ", Dosage: " + dosage + "mg, Frequency: " + frequency + ", Scheduled: " + scheduledTime + ", Taken on: " + intakeDate + ", Taken: " + taken + ", Year: " + yearPrescribed + ", For: " + condition;
    }
}
