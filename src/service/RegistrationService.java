package service;

import model.Student;

public interface RegistrationService {
    void addCourseToCatalog(String id, String name, int capacity);
    void registerStudent(Student student, String courseId);
    void displayAvailableCourses();
}