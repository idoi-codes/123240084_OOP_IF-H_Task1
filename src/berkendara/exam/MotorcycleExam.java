package berkendara.exam;
import berkendara.model.Student;
import berkendara.vehicles.Motorcycle;

public class MotorcycleExam implements Exam {
    private Motorcycle vehicle = new Motorcycle();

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