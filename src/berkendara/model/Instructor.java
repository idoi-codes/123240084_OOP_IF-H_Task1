package berkendara.model;

public class Instructor {
    private String name;

    public Instructor(String name) {
        this.name = name;
    }

    public void giveClearance(Student student) {
        student.setInstructorClearance(true);
        System.out.println("Instructor " + name + " gave clearance to " + student.getName());
    }
}