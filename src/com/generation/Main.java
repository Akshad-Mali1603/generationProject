package com.generation;

import com.generation.model.Student;
import com.generation.model.Course;
import com.generation.service.StudentService;
import java.util.Scanner;

public class Main {

    public static void gradeStudent(StudentService studentService, Scanner scanner) {
        System.out.println("Enter Student ID:");
        String studentId = scanner.nextLine();

        Student student = studentService.getStudentById(studentId);
        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        for (Course course : student.getEnrolledCourses()) {
            System.out.println("Enter grade for " + course.getName() + ": ");
            double grade = 0;
            try {
                grade = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Setting grade to 0.");
            }
            student.setGrade(course, grade);
        }

        System.out.println("Grading complete for " + student.getName());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentService studentService = new StudentService();

        // Example setup
        Student student = new Student("S01", "Alice");
        Course javaCourse = new Course("C101", "Java Programming");
        student.enrollToCourse(javaCourse);

        studentService.addStudent(student);

        gradeStudent(studentService, scanner);
        studentService.showSummary();
    }
}
