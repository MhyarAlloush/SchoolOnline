package com.bootcamp.onlineschool.model;

import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student extends User {
    private double gpa;
    private int age;
    private List<Course> enrolledCourses= new ArrayList<>();
    
    // Constructor with required fields
    public Student(String studentId, String name, String email, int age) {
        super(studentId, name, email);
        this.gpa = 0.0;
        validateAge(age);
        this.age=age;
    }
    
    // Constructor with all fields
    public Student(String studentId, String name, String email, double gpa, int age) {
        super(studentId, name, email);
        this.gpa = gpa;
        validateAge(age);
        this.age=age;
    }
    
    private static void validateAge(int age) {
    if (age < 16 || age > 100) {
        throw new IllegalArgumentException("Age must be between 16 and 100");
    }
}
    // Getters and Setters
    public double getGpa() {
        return gpa;
    }

    public int getAge() {
        return age;
    }
    
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
    }
    public void setAge(int age) {
        validateAge(age);
        this.age = age;
    }

    @Override 
    public String getRole() {
        return "Student";
    }
    // Validate email format
    public boolean isValidEmail() {
        return getEmail() != null && getEmail().contains("@") && getEmail().contains(".") && getEmail().endsWith("@school.edu");
    }

    public void enrollInCourse(Course course) {
        if (course != null && !enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    public void dropCourse(String courseId) {
        enrolledCourses.removeIf(course -> course.getCourseId().equals(courseId));
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }
    
    public int getTotalCredits() {
        int credits=0;
        for (Course c : enrolledCourses){
            credits+=c.getCredits();
        }
        return credits;
    }
    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', gpa=%.2f, age=%d}", 
                getId(), getName(), getEmail(), getGpa(), getAge());
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(getId(), student.getId());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    public double calculateGpa(Map<Course, String> grades){
        if(grades==null){
            throw new IllegalArgumentException("Map can't be null");
            
        }
        if(grades.isEmpty()){
            setGpa(0.0);
            return 0.0;
        }
        double totalQualityPoints = 0;
        int totalCredits = 0;

        for (Map.Entry<Course, String> entry : grades.entrySet()) {
            Course c = entry.getKey();
            String g=entry.getValue();
            if (c == null || g == null || c.getCredits() <= 0) {
            throw new IllegalArgumentException("Each course must have positive credits and a grade");
        }

            totalCredits += c.getCredits();
            double points;
            switch (g.toUpperCase().trim()) {
                case "A":
                    points=4.0;
                    break;

                case "B":
                    points=3.0;
                    break;
            
                case "C":
                    points=2.0;
                    break;
            
                case "D":
                    points=1.0;
                    break;


                case "F":
                    points=0.0;
                    break;
            
                default:
                    throw new IllegalArgumentException("Invalid grade input: "+ g );
            }

            totalQualityPoints += points*c.getCredits();
        }
        double gpa=totalQualityPoints / totalCredits;
        setGpa(gpa);
        return gpa;
    }
}
