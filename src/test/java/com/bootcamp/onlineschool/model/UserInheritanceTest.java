package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

@DisplayName("User inheritance and polymorphism tests")
class UserInheritanceTest {

    @Test
    @DisplayName("User polymorphism")
    void testPolymorphism() {
        User student = new Student("STU001", "Alice", "alice@school.edu", 20);
        User teacher = new Teacher("TCH001", "Bob", "bob@school.edu", "Computer Science");

        assertEquals("Student", student.getRole());
        assertEquals("Teacher", teacher.getRole());
    }

    @Test
    @DisplayName("Student and Teacher inherit common User fields")
    void testInheritance() {
        Student student = new Student("STU002", "Carol", "carol@school.edu", 21);
        Teacher teacher = new Teacher("TCH002", "Dan", "dan@school.edu", "Mathematics");

        student.setName("Carol Updated");
        student.setEmail("updated@school.edu");
        teacher.setName("Dan Updated");
        teacher.setEmail("teacher@school.edu");

        assertEquals("STU002", student.getId());
        assertEquals("Carol Updated", student.getName());
        assertEquals("TCH002", teacher.getId());
        assertEquals("Dan Updated", teacher.getName());
        assertEquals("teacher@school.edu", teacher.getEmail());
    }

    @Test
    @DisplayName("Inheritance equals implementation distinguishes concrete user types")
    void testInheritanceEqualsBehavior() {
        User student = new Student("U001", "Alex", "alex@school.edu", 18);
        User teacher = new Teacher("U001", "Alex", "alex@school.edu", "Science");
        User sameStudent = new Student("U001", "Different Name", "different@school.edu", 20);
        User differentStudent = new Student("U002", "Alex", "alex@school.edu", 18);

        assertEquals(sameStudent, student);
        assertNotEquals(differentStudent, student);
        assertNotEquals(teacher, student);
    }
}
