package berkendara.exam;

import berkendara.model.Student;
import berkendara.vehicles.Car;

public class CarExam implements Exam {
    private Car vehicle = new Car();

    @Override
    public void startExam(Student student) {
        System.out.println("Student: " + student.getName());
        System.out.println("Vehicle Exam: " + vehicle.getType());
        
        if (student.isEligible()) {
            System.out.println("Status: Allowed to take exam");
        } else {
            System.out.println("Status: Not eligible for exam");
        }
        System.out.println("-----------------------------");
    }
}