package problem;
import java.util.ArrayList;

public class StudentManager {
    ArrayList<Student> students = new ArrayList<>();

    public static void printList(ArrayList<?> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("The list is empty.");
            return;
        }
        System.out.println(list);
    }

    public void addStudent(Student student) {

    // Check for duplicate IDs
    for (Student s : students) {

        if (s.getStudent_ID() == student.getStudent_ID()) {
            System.out.println("Student ID already exists!");
            return;
        }
    }

        students.add(student);
        System.out.println("Student added successfully!");
    }
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();


    }
}
