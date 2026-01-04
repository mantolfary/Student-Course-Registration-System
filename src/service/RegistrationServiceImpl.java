package service;

import lombok.Data;
import model.Course;
import model.Student;

import java.util.ArrayList;
import java.util.List;

@Data
public class RegistrationServiceImpl implements RegistrationService {
    private List<Course> courseCatalog;

    public RegistrationServiceImpl() {
        this.courseCatalog = new ArrayList<>();
    }

    @Override
    public void addCourseToCatalog(String id, String name, int capacity) {
        Course newCourse = new Course(id, name, capacity);
        courseCatalog.add(newCourse);
        System.out.println("Admin: Added course " + name);
    }

    @Override
    public void displayAvailableCourses() {
        System.out.println("\n--- Available Courses ---");
        for (Course c : courseCatalog) {
            System.out.println(c.toString());
        }
        System.out.println("-------------------------");
    }

    @Override
    public void registerStudent(Student student, String courseId) {
        Course course = findCourse(courseId);

        if (course == null) {
            System.out.println("Error: Course ID " + courseId + " not found.");
            return;
        }

        if (course.getAvailableSeats() > 0) {
            course.enroll();
            student.addCourse(course);
            System.out.println("Success: " + student.getName() + " registered for " + course.getCourseName());
        } else {
            System.out.println("Failed: Course " + course.getCourseName() + " is full.");
        }
    }

    // Helper method
    private Course findCourse(String courseId) {
        for (Course c : courseCatalog) {
            if (c.getCourseId().equalsIgnoreCase(courseId)) {
                return c;
            }
        }
        return null;
    }
}