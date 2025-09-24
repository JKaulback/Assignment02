package SchoolManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class ClassesManager {
    
    private List<Class> classes;

    public ClassesManager() {
        classes = new ArrayList<>();
    }

    
    public void scheduleClasses(Class classInfo) {
        classes.add(classInfo);
        System.out.println("Class scheduled: " + classInfo.getClassName());
    }
    
}
