import java.util.ArrayList;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        student.calculateGrade();
        students.add(student);
    }

    public void displayAllStudents() {
        for (Student s : students) {
            s.displayDetails();
        }
    }

    public void searchStudentById(int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                s.displayDetails();
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public void updateMarks(int id, double newMarks) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                s.setMarks(newMarks);
                s.calculateGrade();
                System.out.println("Marks updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public void findTopper() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        Student topper = students.get(0);

        for (Student s : students) {
            if (s.getMarks() > topper.getMarks()) {
                topper = s;
            }
        }

        System.out.println("Top Performer:");
        topper.displayDetails();
    }
}
