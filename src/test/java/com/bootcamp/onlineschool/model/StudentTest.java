package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {
    
    private Student student;
    
    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe", "john@school.edu",18);
    }
    
    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should validate email format")
    public void testEmailValidation() {
        Student validStudent = new Student("STU001", "John Doe", "john@school.edu", 18);
        assertTrue(validStudent.isValidEmail());

        Student invalidStudent1 = new Student("STU002", "Jane Doe", "invalid-email", 20);
        Student invalidStudent2 = new Student("STU003", "Bob Smith", "bob@school.com", 22);
        assertFalse(invalidStudent1.isValidEmail());
        assertFalse(invalidStudent2.isValidEmail());
    }
    
    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());
        
        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());
        
        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }
    
    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");
        
        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }
    
    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        String result = student.toString();
        
        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("3.80"));
    }
    
    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", "different@school.edu", 18);
        Student student3 = new Student("STU002", "John Doe", "john@school.edu", 18);
        
        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }

    @Test 
    @DisplayName ("should throw exception for invalid age")
    public void testInvalidAge() {
        assertThrows(IllegalArgumentException.class, () -> new Student("STU004", "Invalid", "invalid@school.edu", 3, 15));
        assertThrows(IllegalArgumentException.class, () -> new Student("STU005", "Invalid", "invalid@school.edu", 3, -1));
        assertThrows(IllegalArgumentException.class, () -> new Student("STU006", "Invalid", "invalid@school.edu", 3, 105));
    }

    @Test
    @DisplayName("Should enroll in courses, prevent duplicates, and total credits")
    public void testEnrollmentAndCredits() {
        Course java = new Course("CS101", "Java", 3);
        Course math = new Course("MATH101", "Math", 4);

        student.enrollInCourse(java);
        student.enrollInCourse(math);
        student.enrollInCourse(new Course("CS101", "Java", 3));

        assertEquals(2, student.getEnrolledCourses().size());
        assertEquals(7, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should drop enrolled courses and ignore courses not enrolled")
    public void testDroppingCourses() {
        Course java = new Course("CS101", "Java", 3);
        Course math = new Course("MATH101", "Math", 4);
        Course cpp = new Course("CS999", "Unknown", 2);
        student.enrollInCourse(java);
        student.enrollInCourse(math);

        student.dropCourse("CS101");
        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals(4, student.getTotalCredits());

        student.dropCourse("CS999");

        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals(4, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should calculate a perfect GPA for all A grades")
    public void testPerfectGpa() {
        Course java = new Course("CS101", "Java", 3);
        Course math = new Course("MATH101", "Math", 4);

        double result = student.calculateGpa(Map.of(java, "A", math, "A"));

        assertEquals(4.0, result, 0.001);
        assertEquals(4.0, student.getGpa(), 0.001);
    }

    @Test
    @DisplayName("Should calculate GPA for mixed grades")
    public void testMixedGradeGpa() {
        Course java = new Course("CS101", "Java", 3);
        Course math = new Course("MATH101", "Math", 3);
        Course history = new Course("HIST101", "History", 3);
        Course science = new Course("SCI101", "Science", 3);

        double result = student.calculateGpa(
                Map.of(java, "A", math, "B", history, "C", science, "D"));

        assertEquals(2.5, result, 0.001);
        assertEquals(2.5, student.getGpa(), 0.001);
    }

    @Test
    @DisplayName("Should reject an invalid grade")
    public void testInvalidGrade() {
        Course java = new Course("CS101", "Java", 3);

        assertThrows(IllegalArgumentException.class,
                () -> student.calculateGpa(Map.of(java, "X")));
        assertEquals(0.0, student.getGpa(), 0.001);
    }

    @Test
    @DisplayName("Should set GPA to zero for an empty grade map")
    public void testEmptyGradeMap() {
        student.setGpa(3.0);

        double result = student.calculateGpa(Map.of());

        assertEquals(0.0, result, 0.001);
        assertEquals(0.0, student.getGpa(), 0.001);
    }

    @Test
    @DisplayName("Should weight GPA by course credits")
    public void testGpaWithDifferentCourseCredits() {
        Course java = new Course("CS101", "Java", 3);
        Course art = new Course("ART101", "Art", 1);

        double result = student.calculateGpa(Map.of(java, "A", art, "F"));

        assertEquals(3.0, result, 0.001);
        assertEquals(3.0, student.getGpa(), 0.001);
    }
}
