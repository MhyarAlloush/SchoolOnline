package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("StudentRegistry Parameterized Tests")
public class StudentRegistryParameterizedTest {

    private StudentRegistry registry;

    @BeforeEach
    @DisplayName("Create a new registry for each test")
    public void setUp() {
        registry = new StudentRegistry();
    }

    @ParameterizedTest(name = "{index}: {0}")
    @ValueSource(strings = {
            "alice@school.edu",
            "john.doe@university.org",
            "maria.rossi@college.edu",
            "student+math@example.com",
            "first_last@school.co.uk",
            "name123@domain.net",
            "a.b@sub.domain.org",
            "user-name@campus.edu",
            "x@y.org",
            "zoe@dept.university.edu"
    })
    @DisplayName("Should accept valid email addresses")
    public void testValidEmails(String email) {
        registry.addStudent(new Student("STU001", "Test Student", email));

        assertEquals(1, registry.getStudentCount());
    }

    @ParameterizedTest(name = "{index}: {0}")
    @ValueSource(strings = {
            "plainaddress",
            "alice.smith.example.com",
            "student@school",
            "user@localhost",
            "student@",
            "",
            " ",
            "no-at-sign",
            "missingdomain@",
            "student@domain"
    })
    @DisplayName("Should reject invalid email addresses")
    public void testInvalidEmails(String email) {
        assertThrows(IllegalArgumentException.class,
                () -> registry.addStudent(new Student("STU001", "Test Student", email)));
    }

    @ParameterizedTest(name = "{index}: {0}, GPA {3}")
    @CsvSource({
            "STU101, Alice Johnson, alice@school.edu, 0.0",
            "STU102, Bob Smith, bob@school.edu, 1.5",
            "STU103, Carol Jones, carol@school.edu, 2.0",
            "STU104, David Brown, david@school.edu, 2.5",
            "STU105, Eva White, eva@school.edu, 3.0",
            "STU106, Frank Green, frank@school.edu, 3.5",
            "STU107, Grace Black, grace@school.edu, 4.0"
    })
    @DisplayName("Should store and retrieve GPA values")
    public void testGpaValues(String id, String name, String email, double gpa) {
        Student student = new Student(id, name, email);
        student.setGpa(gpa);
        registry.addStudent(student);

        Student found = registry.findStudentById(id);
        assertNotNull(found);
        assertEquals(id, found.getStudentId());
        assertEquals(name, found.getName());
        assertEquals(email, found.getEmail());
        assertEquals(gpa, found.getGpa(), 0.001);
    }

    @ParameterizedTest(name = "{index}: {0}")
    @MethodSource("studentRecords")
    @DisplayName("Should find each added student by ID")
    public void testFindStudentById(String id, String name, String email, double gpa) {
        Student student = new Student(id, name, email, gpa);
        registry.addStudent(student);

        assertSame(student, registry.findStudentById(id));
    }

    @Test
    @DisplayName("Should add all 15 students to the registry")
    public void testAddAllStudents() {
        List<Arguments> records = studentRecords().toList();
        for (Arguments record : records) {
            Object[] values = record.get();
            Student student = new Student(
                    (String) values[0],
                    (String) values[1],
                    (String) values[2],
                    (double) values[3]);
            registry.addStudent(student);
        }

        assertEquals(15, registry.getStudentCount());
        for (Arguments record : records) {
            Object[] values = record.get();
            Student found = registry.findStudentById((String) values[0]);
            assertNotNull(found);
            assertEquals(values[1], found.getName());
        }
    }

    private static Stream<Arguments> studentRecords() {
        return Stream.of(
                Arguments.of("STU201", "Student One", "one@school.edu", 2.1),
                Arguments.of("STU202", "Student Two", "two@school.edu", 2.2),
                Arguments.of("STU203", "Student Three", "three@school.edu", 2.3),
                Arguments.of("STU204", "Student Four", "four@school.edu", 2.4),
                Arguments.of("STU205", "Student Five", "five@school.edu", 2.5),
                Arguments.of("STU206", "Student Six", "six@school.edu", 2.6),
                Arguments.of("STU207", "Student Seven", "seven@school.edu", 2.7),
                Arguments.of("STU208", "Student Eight", "eight@school.edu", 2.8),
                Arguments.of("STU209", "Student Nine", "nine@school.edu", 2.9),
                Arguments.of("STU210", "Student Ten", "ten@school.edu", 3.0),
                Arguments.of("STU211", "Student Eleven", "eleven@school.edu", 3.1),
                Arguments.of("STU212", "Student Twelve", "twelve@school.edu", 3.2),
                Arguments.of("STU213", "Student Thirteen", "thirteen@school.edu", 3.3),
                Arguments.of("STU214", "Student Fourteen", "fourteen@school.edu", 3.4),
                Arguments.of("STU215", "Student Fifteen", "fifteen@school.edu", 3.5));
    }

}
