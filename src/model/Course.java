package model;

import lombok.Data;

@Data
public class Course {
    private String courseId;
    private String courseName;
    private int capacity;
    private int enrolledCount;

    public Course(String courseId, String courseName, int capacity) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.capacity = capacity;
        this.enrolledCount = 0;
    }


//    public String getCourseId() { return courseId; }
//    public String getCourseName() { return courseName; }
    public int getAvailableSeats() { return capacity - enrolledCount; }

    public boolean enroll() {
        if (enrolledCount < capacity) {
            enrolledCount++;
            return true;
        }
        return false;
    }

    public void drop() {
        if (enrolledCount > 0) {
            enrolledCount--;
        }
    }

    @Override
    public String toString() {
        return String.format("%s: %s (Seats: %d/%d)", courseId, courseName, enrolledCount, capacity);
    }
}