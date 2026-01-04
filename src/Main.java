import model.Student;
import service.RegistrationService;
import service.RegistrationServiceImpl;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize System
        RegistrationService system = new RegistrationServiceImpl();

        // 2. Admin adds courses
        system.addCourseToCatalog("CS101", "Intro to Java", 2); // Capacity of 2
        system.addCourseToCatalog("CS102", "Data Structures", 5);

        // 3. Create Students
        Student s1 = new Student("S001", "Dara");
        Student s2 = new Student("S002", "Vibol");
        Student s3 = new Student("S003", "Sokha");

        // 4. View Courses
        system.displayAvailableCourses();

        // 5. Registration Process
        system.registerStudent(s1, "CS101"); // Dara takes the 1st seat
        system.registerStudent(s2, "CS101"); // Vibol takes the 2nd seat
        system.registerStudent(s3, "CS101"); // Sokha tries, but it should be FULL

        system.registerStudent(s3, "CS102"); // Sokha takes Data Structures instead

        // 6. View Schedules
        System.out.println();
        s1.printSchedule();
        s3.printSchedule();

        // 7. Check Catalog Status (CS101 should be full)
        system.displayAvailableCourses();
    }
}