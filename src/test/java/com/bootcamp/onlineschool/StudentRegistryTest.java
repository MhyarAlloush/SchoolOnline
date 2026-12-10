package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for StudentRegistry class
 * Demonstrates:
 * - Testing collections
 * - Testing search and filter operations
 * - Testing sorting
 * - Testing edge cases
 */
@DisplayName("StudentRegistry Class Tests")
public class StudentRegistryTest {
    
    private StudentRegistry registry;
    private Student student1;
    private Student student2;
    private Student student3;
    
    @BeforeEach
    public void setUp() {
        registry = new StudentRegistry();
        student1 = new Student("STU001", "Alice Johnson", "alice@school.edu", 3.8, 22);
        student2 = new Student("STU002", "Bob Smith", "bob@school.edu", 3.5, 23);
        student3 = new Student("STU003", "Charlie Brown", "charlie@school.edu", 3.9, 24);
    }
    
    @Test
    @DisplayName("Should add students to registry")
    public void testAddStudent() {
        registry.addStudent(student1);
        assertEquals(1, registry.getStudentCount());
        
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
    }
    
    @Test
    @DisplayName("Should throw exception when adding null student")
    public void testAddNullStudent() {
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(null));
    }
    
    @Test
    @DisplayName("Should throw exception when adding student with invalid email")
    public void testAddStudentWithInvalidEmail() {
        Student invalidStudent = new Student("STU004", "Invalid", "invalid-email", 24);
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(invalidStudent));
    }
    
    @Test
    @DisplayName("Should find student by ID")
    public void testFindStudentById() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        
        Student found = registry.findStudentById("STU001");
        assertNotNull(found);
        assertEquals("Alice Johnson", found.getName());
        
        Student notFound = registry.findStudentById("STU999");
        assertNull(notFound);
    }
    
    @Test
    @DisplayName("Should find students by name")
    public void testFindStudentsByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> results = registry.findStudentsByName("Charlie");
        assertEquals(1, results.size());
        assertEquals("Charlie Brown", results.get(0).getName());
        
        List<Student> allResults = registry.findStudentsByName("a");
        assertEquals(2, allResults.size()); // Alice and Charlie
    }

    @Test
    @DisplayName("Should find students by email")
    public void testFindStudentByEmail() {
    registry.addStudent(student1);

    assertEquals(student1, registry.findStudentByEmail("alice@school.edu"));
    assertEquals(student1, registry.findStudentByEmail("ALICE@school.edu"));
    assertNull(registry.findStudentByEmail("missing@school.edu"));
    assertNull(registry.findStudentByEmail(null));
    assertNull(registry.findStudentByEmail(""));
}

    @Test
    @DisplayName("Should find students within an inclusive GPA range")
    public void testFindStudentsByGpaRangeInclusiveBoundaries() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        List<Student> results = registry.findStudentsByGpaRange(3.5, 3.8);

        assertEquals(2, results.size());
        assertTrue(results.contains(student2));
        assertTrue(results.contains(student1));
    }

    @Test
    @DisplayName("Should return no GPA matches and all students when appropriate")
    public void testFindStudentsByGpaRangeNoMatchesAndAllMatches() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        assertTrue(registry.findStudentsByGpaRange(0.0, 1.0).isEmpty());
        assertEquals(3, registry.findStudentsByGpaRange(0.0, 4.0).size());
    }

    @Test
    @DisplayName("Should reject a GPA range with minimum greater than maximum")
    public void testFindStudentsByGpaRangeInvalidRange() {
        assertThrows(IllegalArgumentException.class,
                () -> registry.findStudentsByGpaRange(3.8, 3.5));
    }

    @Test
    @DisplayName("Should find students by exact, case-sensitive email domain")
    public void testFindStudentsByEmailDomain() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        assertEquals(3, registry.findStudentsByEmailDomain("school.edu").size());
        assertTrue(registry.findStudentsByEmailDomain("edu").isEmpty());
        assertTrue(registry.findStudentsByEmailDomain("SCHOOL.EDU").isEmpty());
    }

    @Test
    @DisplayName("Should reject a null email domain")
    public void testFindStudentsByEmailDomainNull() {
        assertThrows(IllegalArgumentException.class,
                () -> registry.findStudentsByEmailDomain(null));
    }

    @Test
    @DisplayName("Should return no matches for an empty registry")
    public void testSearchesOnEmptyRegistry() {
        assertTrue(registry.findStudentsByGpaRange(0.0, 4.0).isEmpty());
        assertTrue(registry.findStudentsByEmailDomain("school.edu").isEmpty());
    }

    
    @Test
    @DisplayName("Should remove student from registry")
    public void testRemoveStudent() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
        
        boolean removed = registry.removeStudent("STU001");
        assertTrue(removed);
        assertEquals(1, registry.getStudentCount());
        
        boolean notRemoved = registry.removeStudent("STU999");
        assertFalse(notRemoved);
    }
    
    @Test
    @DisplayName("Should sort students by name")
    public void testSortByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSortedByName();
        assertEquals(3, sorted.size());
        assertEquals("Alice Johnson", sorted.get(0).getName());
        assertEquals("Bob Smith", sorted.get(1).getName());
        assertEquals("Charlie Brown", sorted.get(2).getName());
    }
    
    @Test
    @DisplayName("Should sort students by GPA descending")
    public void testSortByGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSortedByGpa();
        assertEquals(3, sorted.size());
        assertEquals(3.9, sorted.get(0).getGpa());
        assertEquals(3.8, sorted.get(1).getGpa());
        assertEquals(3.5, sorted.get(2).getGpa());
    }

    @Test
    @DisplayName("Should return the requested top students by GPA and preserve tie order")
    public void testGetTopStudentsByGpaWithTies() {
        Student firstTie = new Student("STU004", "Zoe", "zoe@school.edu", 3.9, 20);
        Student secondTie = new Student("STU005", "Amy", "amy@school.edu", 3.9, 20);
        registry.addStudent(student1);
        registry.addStudent(firstTie);
        registry.addStudent(secondTie);

        List<Student> topStudents = registry.getTopStudents(2);

        assertEquals(2, topStudents.size());
        assertSame(firstTie, topStudents.get(0));
        assertSame(secondTie, topStudents.get(1));
    }

    @Test
    @DisplayName("Should reject zero or negative top-student counts")
    public void testGetTopStudentsRejectsNonPositiveCount() {
        registry.addStudent(student1);

        assertThrows(IllegalArgumentException.class, () -> registry.getTopStudents(0));
        assertThrows(IllegalArgumentException.class, () -> registry.getTopStudents(-1));
    }

    @Test
    @DisplayName("Should reject a top-student count greater than the registry size")
    public void testGetTopStudentsRejectsCountAboveRegistrySize() {
        registry.addStudent(student1);

        assertThrows(IllegalArgumentException.class, () -> registry.getTopStudents(2));
    }
    
    @Test
    @DisplayName("Should filter students by GPA threshold")
    public void testGetStudentsWithHighGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> highGpa = registry.getStudentsWithHighGpa(3.7);
        assertEquals(2, highGpa.size());
        
        List<Student> veryHighGpa = registry.getStudentsWithHighGpa(3.9);
        assertEquals(1, veryHighGpa.size());
    }
    
    @Test
    @DisplayName("Should calculate average GPA")
    public void testGetAverageGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        double average = registry.getAverageGpa();
        assertEquals((3.8 + 3.5 + 3.9) / 3, average, 0.01);
    }
    
    @Test
    @DisplayName("Should return 0 average GPA for empty registry")
    public void testGetAverageGpaEmpty() {
        assertEquals(0.0, registry.getAverageGpa());
    }

    @Test
    @DisplayName("Should count students in each GPA distribution range")
    public void testGetGpaDistribution() {
        double[] gpas = {4.0, 3.7, 3.69, 2.7, 2.69, 1.7, 1.69, 1.0, 0.99, 0.0};
        for (int i = 0; i < gpas.length; i++) {
            registry.addStudent(new Student(
                    "STU" + i, "Student " + i, "student" + i + "@school.edu", gpas[i], 20));
        }

        Map<String, Integer> distribution = registry.getGpaDistribution();

        assertEquals(2, distribution.get("A"));
        assertEquals(2, distribution.get("B"));
        assertEquals(2, distribution.get("C"));
        assertEquals(2, distribution.get("D"));
        assertEquals(2, distribution.get("F"));
        assertEquals(registry.getStudentCount(),
                distribution.values().stream().mapToInt(Integer::intValue).sum());
    }

    @Test
    @DisplayName("Should return zero counts for an empty GPA distribution")
    public void testGetGpaDistributionEmpty() {
        assertEquals(Map.of("A", 0, "B", 0, "C", 0, "D", 0, "F", 0),
                registry.getGpaDistribution());
    }
    
    @Test
    @DisplayName("Should return students in the top specified percentile")
    public void testGetStudentsByGpaPercentile(){
        Student s1 = new Student("STU001", "Zoe", "zoe@school.edu", 1.0, 20);
        Student s2 = new Student("STU002", "Amy", "amy@school.edu", 2.0, 20);
        Student s3 = new Student("STU003", "bob", "bob@school.edu", 2.9, 20);
        Student s4 = new Student("STU004", "alex", "alex@school.edu", 3.0, 20);
        Student s5 = new Student("STU005", "steve", "steve@school.edu", 3.5, 20);
        Student s6 = new Student("STU005", "max", "max@school.edu", 2.5, 20);
        
        registry.addStudent(s1);
        registry.addStudent(s2);
        registry.addStudent(s3);
        registry.addStudent(s4);
        registry.addStudent(s5);
        registry.addStudent(s6);
        
        assertThrows(IllegalArgumentException.class, () -> registry.getStudentsByGpaPercentile(0));
        
        List<Student> topFiftyStudents = registry.getStudentsByGpaPercentile(50);
        assertEquals(List.of(s5, s4, s3), topFiftyStudents);
        
        List<Student> topHundredStudents = registry.getStudentsByGpaPercentile(100);
        assertEquals(List.of(s5, s4, s3, s6, s2, s1), topHundredStudents);
    }
    @Test
    @DisplayName("Should clear all students")
    public void testClear() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
        
        registry.clear();
        assertEquals(0, registry.getStudentCount());
    }
}
