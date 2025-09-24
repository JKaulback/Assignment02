package SchoolManagementSystem;

public class Main {
    public static void main(String[] args) {

        StudentsManager studMan = new StudentsManager();
        ClassesManager classMan = new ClassesManager();
        EventsManager evenMan = new EventsManager();

        Student student1 = new Student("Alice Johnson");
        studMan.enrollStudent(student1);

        Class class1 = new Class("Biology 101");
        classMan.scheduleClasses(class1);

        Grade grade1 = new Grade("A");
        GradesManager.recordGrades(student1, grade1);

        Event event1 = new Event("Science Fair");
        evenMan.handleSchoolEvents(event1);
    }
}
