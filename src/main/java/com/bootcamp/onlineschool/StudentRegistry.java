package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import java.util.*;
import java.util.stream.Collectors;

/**
 * StudentRegistry class demonstrating:
 * - Collections (ArrayList, HashMap)
 * - Iteration (for-each, Iterator)
 * - Streams API
 * - Lambda expressions
 * - Sorting
 */
public class StudentRegistry {
    private List<Student> students;
    private Map<String, Student> studentMap;
    
    public StudentRegistry() {
        this.students = new ArrayList<>();
        this.studentMap = new HashMap<>();
    }
    
    /**
     * Add a student to the registry
     */
    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (!student.isValidEmail()) {
            throw new IllegalArgumentException("Invalid email format");
        }
        students.add(student);
        studentMap.put(student.getStudentId(), student);
    }
    
    /**
     * Remove a student by ID
     */
    public boolean removeStudent(String studentId) {
        Student student = studentMap.remove(studentId);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }
    
    /**
     * Find a student by ID
     */
    public Student findStudentById(String studentId) {
        return studentMap.get(studentId);
    }
    
    /**
     * Find students by name (partial match)
     */
    public List<Student> findStudentsByName(String name) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Find a student by email, ignoring case.
     */
    public Student findStudentByEmail(String email) {
        if (email == null || email.isBlank()) {
            return null;
        }
        return students.stream()
                .filter(student -> student.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }

    /**
     * Find students whose GPA is within an inclusive range.
     */
    public List<Student> findStudentsByGpaRange(double minimum, double maximum) {
        if (minimum > maximum) {
            throw new IllegalArgumentException("Minimum GPA cannot exceed maximum GPA");
        }
        return students.stream()
                .filter(student -> student.getGpa() >= minimum && student.getGpa() <= maximum)
                .collect(Collectors.toList());
    }

    /**
     * Find students whose email domain exactly matches the supplied domain.
     */
    public List<Student> findStudentsByEmailDomain(String domain) {
        if (domain == null || domain.isBlank()) {
            throw new IllegalArgumentException("Email domain cannot be null or blank");
        }
        return students.stream()
                .filter(student -> {
                    String email = student.getEmail();
                    int atIndex = email == null ? -1 : email.lastIndexOf('@');
                    return atIndex >= 0 && email.substring(atIndex + 1).equals(domain);
                })
                .collect(Collectors.toList());
    }
    
    /**
     * Get all students sorted by name
     */
    public List<Student> getAllStudentsSortedByName() {
        return students.stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());
    }
    
    /**
     * Get all students sorted by GPA (descending)
     */
    public List<Student> getAllStudentsSortedByGpa() {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Return the requested number of students with the highest GPAs.
     */
    public List<Student> getTopStudents(int count) {
        if (count <= 0 || count > students.size()) {
            throw new IllegalArgumentException("Count must be between 1 and the number of students");
        }
        return getAllStudentsSortedByGpa().subList(0, count);
    }

    /**
     * Count students in the standard A-F GPA bands.
     */
    public Map<String, Integer> getGpaDistribution() {
        Map<String, Integer> distribution = new LinkedHashMap<>();
        distribution.put("A", 0);
        distribution.put("B", 0);
        distribution.put("C", 0);
        distribution.put("D", 0);
        distribution.put("F", 0);

        for (Student student : students) {
            double gpa = student.getGpa();
            String grade = gpa >= 3.7 ? "A"
                    : gpa >= 2.7 ? "B"
                    : gpa >= 1.7 ? "C"
                    : gpa >= 1.0 ? "D"
                    : "F";
            distribution.put(grade, distribution.get(grade) + 1);
        }
        return distribution;
    }

    /**
     * Return the highest-GPA students in the requested percentile.
     */
    public List<Student> getStudentsByGpaPercentile(int percentile) {
        if (percentile < 1 || percentile > 100) {
            throw new IllegalArgumentException("Percentile must be between 1 and 100");
        }
        int count = (int) Math.ceil(students.size() * percentile / 100.0);
        return getAllStudentsSortedByGpa().subList(0, count);
    }
    
    /**
     * Get students with GPA above threshold
     */
    public List<Student> getStudentsWithHighGpa(double threshold) {
        return students.stream()
                .filter(s -> s.getGpa() >= threshold)
                .collect(Collectors.toList());
    }
    
    /**
     * Display all students
     */
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in registry");
            return;
        }
        students.forEach(System.out::println);
    }
    
    /**
     * Get total number of students
     */
    public int getStudentCount() {
        return students.size();
    }
    
    /**
     * Get average GPA
     */
    public double getAverageGpa() {
        if (students.isEmpty()) {
            return 0.0;
        }
        return students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);
    }
    
    /**
     * Clear all students
     */
    public void clear() {
        students.clear();
        studentMap.clear();
    }
}
