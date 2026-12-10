package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Teacher class tests")
class TeacherTest {

    private Teacher teacher;

    @BeforeEach
    void setUp() {
        teacher = new Teacher(
                "TCH001",
                "Ada Lovelace",
                "ada@school.edu",
                "Computer Science");
    }

    @Test
    @DisplayName("Teacher identity and role")
    void testIdentityAndRole() {
        assertEquals("TCH001", teacher.getId());
        assertEquals("Ada Lovelace", teacher.getName());
        assertEquals("ada@school.edu", teacher.getEmail());
        assertEquals("Teacher", teacher.getRole());
    }

    @Test
    @DisplayName("Teacher assigns a course")
    void testAssignCourse() {
        Course course = new Course("CS101", "Java", 3);

        teacher.assignCourse(course);

        assertEquals(1, teacher.getCoursesTaught().size());
        assertTrue(teacher.getCoursesTaught().contains(course));
    }

    @Test
    @DisplayName("Teacher rejects null and duplicate courses")
    void testDuplicateAndNullCourse() {
        Course course = new Course("CS101", "Java", 3);

        teacher.assignCourse(course);
        teacher.assignCourse(course);
        teacher.assignCourse(new Course("CS101", "Java", 3));
        teacher.assignCourse(null);

        assertEquals(1, teacher.getCoursesTaught().size());
    }

    @Test
    @DisplayName("Teacher removes an assigned course")
    void testRemoveCourse() {
        Course java = new Course("CS101", "Java", 3);
        teacher.assignCourse(java);

        teacher.removeCourse(java);

        assertFalse(teacher.getCoursesTaught().contains(java));
        assertTrue(teacher.getCoursesTaught().isEmpty());
        assertEquals(0, teacher.getCoursesTaught().size());
    }
}
