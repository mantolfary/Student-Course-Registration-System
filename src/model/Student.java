package model;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Student {
    private String studentId;
    private String name;
    private List<Course> registeredCourses;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.registeredCourses = new ArrayList<>();
    }
//public String getStudentId() { return studentId; }

    public void addCourse(Course course) {
        registeredCourses.add(course);
    }

    public void removeCourse(Course course) {
        registeredCourses.remove(course);
    }

    public void printSchedule() {
        System.out.println("Schedule for " + name + ":");
        if (registeredCourses.isEmpty()) {
            System.out.println("  - No courses registered.");
        } else {
            for (Course c : registeredCourses) {
                System.out.println("  - " + c.getCourseName());
            }
        }
        System.out.println("-----------------------------");
    }
}