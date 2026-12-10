package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class CourseTest {

    @Test
    void testsCourseFieldsAndString() {
        Course course = new Course("CS101", "Java", 3);
        course.setCourseId("CS102");
        course.setName("Advanced Java");
        course.setCredits(4);

        assertEquals("CS102", course.getCourseId());
        assertEquals("Advanced Java", course.getName());
        assertEquals(4, course.getCredits());
        assertEquals("Course{id='CS102', name='Advanced Java', credits=4}", course.toString());
    }

    @Test
    void comparesCoursesByIdAndName() {
        Course course = new Course("CS101", "Java", 3);
        Course sameCourse = new Course("CS101", "Java", 4);
        Course differentCourse = new Course("CS102", "Java", 3);

        assertEquals(course, sameCourse);
        assertEquals(course.hashCode(), sameCourse.hashCode());
        assertNotEquals(course, differentCourse);
    }
}
