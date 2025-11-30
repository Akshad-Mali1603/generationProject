package com.generation.service;

import com.generation.model.Student;
import com.generation.model.Course;
import java.util.*;

public class StudentService {

    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    // Check if student is subscribed
    public boolean isSubscribed(String studentId) {
        return students.stream()
                .anyMatch(s -> s.getId().equals(studentId));
    }

    // Get student by ID
    public Student getStudentById(String studentId) {
        return students.stream()
                .filter(s -> s.getId().equals(studentId))
                .findFirst()
                .orElse(null);
    }

    // Show summary of all students
    public void showSummary() {
        for (Student s : students) {
            System.out.println("Student: " + s.getName() + " (ID: " + s.getId() + ")");
            System.out.println("Enrolled Courses:");
            s.getEnrolledCourses().forEach(c -> System.out.println(" - " + c.getName()));
            System.out.println("Approved Courses:");
            s.getApprovedCourses().forEach(c -> System.out.println(" - " + c.getName()));
            System.out.println("Grades:");
            s.getEnrolledCourses().forEach(c -> System.out.println(" - " + c.getName() + ": " + s.getGrade(c)));
            System.out.println("-------------------------");
        }
    }

    // Calculate average grade for a course
    public double calculateAverageGrade(Course course) {
        return students.stream()
                .filter(s -> s.getEnrolledCourses().contains(course))
                .mapToDouble(s -> s.getGrade(course))
                .average().orElse(0);
    }
}
