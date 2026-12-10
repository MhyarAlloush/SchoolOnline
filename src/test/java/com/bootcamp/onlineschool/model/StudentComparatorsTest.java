package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Student comparator tests")
class StudentComparatorsTest {

    @Test
    @DisplayName("Sorts names case-insensitively")
    void sortsNamesCaseInsensitively() {
        Student zoe = student("1", "Zoe", "zoe@school.edu", 3.0);
        Student bob = student("2", "bob", "bob@school.edu", 3.0);
        Student alice = student("3", "alice", "alice@school.edu", 3.0);
        List<Student> students = new ArrayList<>(Arrays.asList(zoe, bob, alice));

        students.sort(new StudentNameComparator());

        assertEquals(Arrays.asList(alice, bob, zoe), students);
        assertEquals(0, new StudentNameComparator().compare(
                student("4", "ALICE", "a@school.edu", 3.0), alice));
    }

    @Test
    @DisplayName("Sorts by GPA descending, then name ascending")
    void sortsByGpaThenName() {
        Student zoe = student("1", "Zoe", "zoe@school.edu", 3.5);
        Student amy = student("2", "Amy", "amy@school.edu", 3.5);
        Student highestGpa = student("3", "Bob", "bob@school.edu", 4.0);
        List<Student> students = new ArrayList<>(Arrays.asList(zoe, amy, highestGpa));

        students.sort(new StudentGpaNameComparator());

        assertEquals(Arrays.asList(highestGpa, amy, zoe), students);
    }

    @Test
    @DisplayName("Sorts by email domain, then name")
    void sortsByEmailDomainThenName() {
        Student betaDomain = student("1", "Alex", "alex@beta.edu", 3.0);
        Student zoe = student("2", "Zoe", "zoe@alpha.edu", 3.0);
        Student amy = student("3", "Amy", "amy@ALPHA.edu", 3.0);
        List<Student> students = new ArrayList<>(Arrays.asList(betaDomain, zoe, amy));

        students.sort(new StudentEmailDomainComparator());

        assertEquals(Arrays.asList(amy, zoe, betaDomain), students);
    }

    @Test
    @DisplayName("Handles empty and single-student lists for every comparator")
    void handlesEmptyAndSingleStudentLists() {
        Student onlyStudent = student("1", "Only", "only@school.edu", 3.0);
        List<Comparator<Student>> comparators = Arrays.asList(
                new StudentNameComparator(),
                new StudentGpaNameComparator(),
                new StudentEmailDomainComparator());

        for (Comparator<Student> comparator : comparators) {
            List<Student> empty = new ArrayList<>();
            empty.sort(comparator);
            assertEquals(Collections.emptyList(), empty);

            List<Student> single = new ArrayList<>(Collections.singletonList(onlyStudent));
            single.sort(comparator);
            assertEquals(Collections.singletonList(onlyStudent), single);
        }
    }

    @Test
    @DisplayName("Rejects null student arguments for every comparator")
    void rejectsNullStudents() {
        Student validStudent = student("1", "Student", "student@school.edu", 3.0);
        List<Comparator<Student>> comparators = Arrays.asList(
                new StudentNameComparator(),
                new StudentGpaNameComparator(),
                new StudentEmailDomainComparator());

        for (Comparator<Student> comparator : comparators) {
            assertThrows(NullPointerException.class,
                    () -> comparator.compare(null, validStudent));
            assertThrows(NullPointerException.class,
                    () -> comparator.compare(validStudent, null));
        }
    }

    private static Student student(String id, String name, String email, double gpa) {
        return new Student(id, name, email, gpa, 20);
    }
}
