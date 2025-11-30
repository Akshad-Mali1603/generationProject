package com.generation.model;

import java.util.*;

public class Student {

    private String id;
    private String name;
    private List<Course> enrolledCourses = new ArrayList<>();
    private List<Course> approvedCourses = new ArrayList<>();
    private Map<Course, Double> grades = new HashMap<>();

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<Course> getEnrolledCourses() { return enrolledCourses; }

    // Enroll student to a course
    public void enrollToCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    // Check if student is attending a course
    public boolean isAttendingCourse(String courseCode) {
        return enrolledCourses.stream()
                .anyMatch(c -> c.getCode().equals(courseCode));
    }

    // Approve a course for the student
    public void approveCourse(Course course) {
        if (!approvedCourses.contains(course)) {
            approvedCourses.add(course);
        }
    }

    // Check if course is approved
    public boolean isCourseApproved(String courseCode) {
        return approvedCourses.stream()
                .anyMatch(c -> c.getCode().equals(courseCode));
    }

    public List<Course> getApprovedCourses() {
        return new ArrayList<>(approvedCourses);
    }

    // Set grade for a course
    public void setGrade(Course course, double grade) {
        if (enrolledCourses.contains(course)) {
            grades.put(course, grade);
            if (grade >= 60) { // assuming 60 is passing
                approveCourse(course);
            }
        }
    }

    // Get grade for a course
    public double getGrade(Course course) {
        return grades.getOrDefault(course, 0.0);
    }

    // Find all passed courses
    public List<Course> findPassedCourses(double passingGrade) {
        List<Course> passed = new ArrayList<>();
        grades.forEach((course, grade) -> {
            if (grade >= passingGrade) {
                passed.add(course);
            }
        });
        return passed;
    }
}
