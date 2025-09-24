package SchoolManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class StudentsManager {

    private List<Student> students;

    public StudentsManager() {
        students = new ArrayList<>();
    }

    public void enrollStudent(Student student) {
        students.add(student);
        System.out.println("Student enrolled: " + student.getName());
    }
    
}
