    package Model;
    
    public class Symptom {
        private String symptomName; // For instance,  headache or nausea
        private int seriousness; // Rating on a scale from 1 to 10
        private String date; // Date of symptom noted (YYYY-MM-DD format)
        private String notes; // Extra details if the user wants to include
        // Constructor to set up new entry
        public Symptom(String symptomName, int seriousness, String date, String notes) {
            this.symptomName = symptomName;
            this.seriousness = seriousness;
            this.date = date;
            this.notes = notes;
        }
        // Getter and setter methods for accessing the fields
        public String getSymptomName() {
            return symptomName;
        }
        public void setSymptomName(String symptomName) {
            this.symptomName = symptomName;
        }
        public int getSeriousness() {
            return seriousness;
        }
        public void setSeriousness(int seriousness) {
            this.seriousness = seriousness;
        }
        public String getDate() {
            return date;
        }
    
        public void setDate(String date) {
            this.date = date;
        }
        public String getNotes() {
            return notes;
        }
    
        public void setNotes(String notes) {
            this.notes = notes;
        }
    
        // Override toString for easy display in lists
        @Override
        public String toString() {
            return "Symptom: " + symptomName + ", Seriousness: " + seriousness + ", Date: " + date;
        }
    }
