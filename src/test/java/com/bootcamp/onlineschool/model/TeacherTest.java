package com.bootcamp.onlineschool.model;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Teacher Class Tests")
public class TeacherTest {

    private Teacher teacher;

    @BeforeEach
    @DisplayName("Set up a teacher for each test")
    public void setUp() {
        teacher = new Teacher("T001", "John Doe", "john.doe@university.edu",
                "Computer Science", 5.0, List.of("Java Programming", "Data Structures"));
    }

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("Should create teacher with valid data")
        public void testTeacherCreation() {
            assertNotNull(teacher);
            assertEquals("T001", teacher.id);
            assertEquals("John Doe", teacher.name);
            assertEquals("john.doe@university.edu", teacher.email);
            assertEquals("Computer Science", teacher.department);
            assertEquals(5.0, teacher.yearsOfExperience);
            assertEquals(2, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should reject a null email")
        public void testNullEmail() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Teacher("T002", "Jane Smith", null, "Math", 3.0, List.of()));
        }

        @Test
        @DisplayName("Should reject an email without @")
        public void testEmailWithoutAtSign() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Teacher("T002", "Jane Smith", "jane.university.edu",
                            "Math", 3.0, List.of()));
        }

        

        @Test
        @DisplayName("Should allow zero years of experience")
        public void testZeroExperience() {
            Teacher newTeacher = new Teacher("T002", "Jane Smith", "jane@university.edu",
                    "Math", 0.0, List.of());

            assertEquals(0.0, newTeacher.yearsOfExperience);
        }
    }

    @Nested
    @DisplayName("Course Management Tests")
    class CourseManagementTests {

        @Test
        @DisplayName("Should return the number of courses")
        public void testCourseCount() {
            assertEquals(2, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should add a course")
        public void testAddCourse() {
            teacher.addCourse("Algorithms");

            assertTrue(teacher.courses.contains("Algorithms"));
            assertEquals(3, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should not add the same course twice")
        public void testAddDuplicateCourse() {
            assertThrows(IllegalArgumentException.class,
                    () -> teacher.addCourse("Java Programming"));
        }

        @Test
        @DisplayName("Should remove a course")
        public void testRemoveCourse() {
            teacher.removeCourse("Java Programming");

            assertFalse(teacher.courses.contains("Java Programming"));
        }

        @Test
        @DisplayName("Should update the count after removing a course")
        public void testCourseCountAfterRemoval() {
            teacher.removeCourse("Java Programming");

            assertEquals(1, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should allow removing the last course")
        public void testRemoveLastCourse() {
            Teacher oneCourseTeacher = new Teacher("T002", "Jane Smith", "jane@university.edu",
                    "Math", 3.0, List.of("Calculus"));
            oneCourseTeacher.removeCourse("Calculus");

            assertEquals(0, oneCourseTeacher.getCourseCount());
        }
    }

    @Nested
    @DisplayName("Experience Tests")
    class ExperienceTests {
        @Test
        @DisplayName("Should reject negative years of experience")
        public void testNegativeExperience() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Teacher("T002", "Jane Smith", "jane@university.edu",
                            "Math", -1.0, List.of()));
        }

        @Test
        @DisplayName("Should not count less than five years as experienced")
        public void testLessThanFiveYears() {
            Teacher teacherWithLessExperience = new Teacher("T003", "Alex Smith", "alex@example.com",
                    "Science", 4.9, List.of());
            assertFalse(teacherWithLessExperience.isExperienced());
        }

        @Test
        @DisplayName("Should count five years as experienced")
        public void testFiveYears() {
            Teacher teacherWithFiveYears = new Teacher("T003", "Alex Smith", "alex@example.com",
                    "Science", 5.0, List.of());
            assertTrue(teacherWithFiveYears.isExperienced());
        }

        @Test
        @DisplayName("Should count more than five years as experienced")
        public void testMoreThanFiveYears() {
            Teacher teacherWithMoreExperience = new Teacher("T003", "Alex Smith", "alex@example.com",
                    "Science", 10.0, List.of());
            assertTrue(teacherWithMoreExperience.isExperienced());
        }
    }

    @Nested
    @DisplayName("Validation Tests")
    class ValidationTests {

        @Test
        @DisplayName("Should reject adding a null course")
        public void testAddNullCourse() {
            assertThrows(IllegalArgumentException.class, () -> teacher.addCourse(null));
        }

        @Test
        @DisplayName("Should reject adding a blank course")
        public void testAddBlankCourse() {
            assertThrows(IllegalArgumentException.class, () -> teacher.addCourse("  "));
        }

        @Test
        @DisplayName("Should reject removing a null course")
        public void testRemoveNullCourse() {
            assertThrows(IllegalArgumentException.class, () -> teacher.removeCourse(null));
        }

        @Test
        @DisplayName("Should reject removing a blank course")
        public void testRemoveBlankCourse() {
            assertThrows(IllegalArgumentException.class, () -> teacher.removeCourse("  "));
        }

        @Test
        @DisplayName("Should reject removing a course the teacher does not have")
        public void testRemoveUnassignedCourse() {
            assertThrows(IllegalArgumentException.class, () -> teacher.removeCourse("Physics"));
        }
    }

}
