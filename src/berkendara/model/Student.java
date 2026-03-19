package berkendara.model;

public class Student {
    private String name;
    private String nik;
    private int trainingSessions;
    private boolean instructorClearance;

    public Student(String name, String nik) {
        this.name = name;
        this.nik = nik;
        this.trainingSessions = 0;
        this.instructorClearance = false;
    }

    public void addTrainingSession() {
        this.trainingSessions++;
    }

    public boolean isEligible() {
        return this.trainingSessions >= 3 || this.instructorClearance;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setInstructorClearance(boolean status) { this.instructorClearance = status; }
    public int getTrainingSessions() { return trainingSessions; }
}