package berkendara.main;

import berkendara.model.*;
import berkendara.exam.*;

public class Main {
    public static void main(String[] args) {
        // 1. Scenario: Student with 3+ sessions
        Student andi = new Student("Andi", "12345");
        andi.addTrainingSession();
        andi.addTrainingSession();
        andi.addTrainingSession();
        
        Exam motorExam = new MotorcycleExam();
        motorExam.startExam(andi);

        // 2. Scenario: Student with insufficient sessions
        Student budi = new Student("Budi", "67890");
        budi.addTrainingSession();
        
        Exam carExam = new CarExam();
        carExam.startExam(budi);

        // 3. Scenario: Student with Instructor Clearance
        Student citra = new Student("Citra", "11223");
        Instructor instructor = new Instructor("Mr. Smith");
        
        instructor.giveClearance(citra);
        Exam busExam = new BusExam();
        busExam.startExam(citra);
    }
}