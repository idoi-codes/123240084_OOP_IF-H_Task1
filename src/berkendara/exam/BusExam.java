package berkendara.exam;

import berkendara.model.Student;
import berkendara.vehicles.Bus;

public class BusExam implements Exam {
    private Bus vehicle = new Bus();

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