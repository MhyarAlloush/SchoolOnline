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
        studentMap.put(student.getId(), student);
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
     * Find students by email 
     */

     public Student findStudentByEmail(String email){
        
        return students.stream()
                .filter(s -> s.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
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
     * Count students in each GPA letter-grade range.
     */
    public Map<String, Integer> getGpaDistribution() {
        Map<String, Integer> distribution = new LinkedHashMap<>();
        distribution.put("A", 0);
        distribution.put("B", 0);
        distribution.put("C", 0);
        distribution.put("D", 0);
        distribution.put("F", 0);

        students.stream()
                .map(Student::getGpa)
                .map(gpa -> {
                    if (gpa >= 3.7) return "A";
                    if (gpa >= 2.7) return "B";
                    if (gpa >= 1.7) return "C";
                    if (gpa >= 1.0) return "D";
                    return "F";
                })
                .forEach(grade -> distribution.merge(grade, 1, Integer::sum));

        return distribution;
    }
    
    public List<Student> getTopStudents(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Number of top students must be positive");
        }
        if (n > students.size()) {
            throw new IllegalArgumentException("Number of top students cannot exceed total number of students");
        }

        return getAllStudentsSortedByGpa().stream()
                .limit(n)
                .collect(Collectors.toList());
    }

    public List<Student> getStudentsByGpaPercentile(double percentile){
        if(percentile <= 0 || percentile > 100){
            throw new IllegalArgumentException("Percentile must be between 0 and 100");
        }
        int studentCount = (int)Math.ceil((percentile/100) * students.size());

        return getTopStudents(studentCount).stream()
               .collect(Collectors.toList());


    }


    /**
     * Clear all students
     */
    public void clear() {
        students.clear();
        studentMap.clear();
    }

    public List<Student> findStudentsByGpaRange(double min, double max){
        if(min > max){
            throw new IllegalArgumentException("Min can't be greater than Max");
        }
        return students.stream()
            .filter(s -> s.getGpa() >= min && s.getGpa() <= max)
            .collect(Collectors.toList());
    }

    public List<Student> findStudentsByEmailDomain(String domain){
        if(domain==null || domain.trim().isEmpty()){
            throw new IllegalArgumentException("Domain can't be empty");
        }
        String normalizedDomain = domain.trim();
        return students.stream()
            .filter(s -> s.getEmail()
                .substring(s.getEmail().lastIndexOf('@') + 1)
                .equals(normalizedDomain))
            .collect(Collectors.toList());
        
    }

    public List<Student> getAllStudentsSorted(Comparator<Student> comparator){
        List<Student> sorted = new ArrayList<>(students);
        sorted.sort(comparator);
        return sorted;
    }


}
