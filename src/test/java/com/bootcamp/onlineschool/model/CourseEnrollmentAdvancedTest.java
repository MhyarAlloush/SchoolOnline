package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Advanced Course Enrollment Tests")
public class CourseEnrollmentAdvancedTest {

    private Course course;

    @BeforeEach
    public void setUp() {
        course = new Course("CS101", "Advanced Java", 3, "Dr. Smith", 30);
    }

    @Nested
    @DisplayName("CapacityTests")
    class CapacityTests {

        @Test
        @DisplayName("Should enroll students up to capacity")
        public void testEnrollUpToCapacity() {
            for (int i = 0; i < 30; i++) {
                assertTrue(course.enrollStudent());
            }

            assertEquals(30, course.getEnrolledStudents());
        }

        @Test
        @DisplayName("Should reject enrollment beyond capacity")
        public void testRejectEnrollmentBeyondCapacity() {
            for (int i = 0; i < 30; i++) {
                course.enrollStudent();
            }

            assertFalse(course.enrollStudent());
            assertEquals(30, course.getEnrolledStudents());
        }

        @Test
        @DisplayName("Should calculate available seats correctly")
        public void testCalculateAvailableSeats() {
            assertEquals(30, course.getAvailableSeats());

            course.enrollStudent();
            course.enrollStudent();
            course.enrollStudent();

            assertEquals(27, course.getAvailableSeats());
        }

        @Test
        @DisplayName("Should report zero available seats when full")
        public void testReportZeroSeatsWhenFull() {
            for (int i = 0; i < 30; i++) {
                course.enrollStudent();
            }

            assertEquals(0, course.getAvailableSeats());
        }

        @Test
        @DisplayName("Should report course not full below capacity")
        public void testReportNotFullBelowCapacity() {
            for (int i = 0; i < 29; i++) {
                course.enrollStudent();
            }

            assertFalse(course.isFull());
        }

        @Test
        @DisplayName("Should report course full at capacity")
        public void testReportFullAtCapacity() {
            for (int i = 0; i < 30; i++) {
                course.enrollStudent();
            }

            assertTrue(course.isFull());
        }

        @Test
        @DisplayName("Should restore an available seat after unenrollment")
        public void testRestoreSeatAfterUnenrollment() {
            course.enrollStudent();
            assertEquals(29, course.getAvailableSeats());

            assertTrue(course.unenrollStudent());

            assertEquals(30, course.getAvailableSeats());
            assertFalse(course.isFull());
        }

        @Test
        @DisplayName("Should enforce a custom course capacity")
        public void testEnforceCustomCapacity() {
            Course smallCourse = new Course("CS999", "Special Topic", 1,
                    "Dr. Smith", 5);

            for (int i = 0; i < 5; i++) {
                assertTrue(smallCourse.enrollStudent());
            }

            assertTrue(smallCourse.isFull());
            assertFalse(smallCourse.enrollStudent());
            assertEquals(0, smallCourse.getAvailableSeats());
        }
    }

    @Nested
    @DisplayName("WaitlistTests")
    class WaitlistTests {

        private Student createStudent(int number) {
            return new Student(
                    "S" + number,
                    "Student " + number,
                    "student" + number + "@example.com"
            );
        }

        @Test
        @DisplayName("Should add a student to the waitlist when full")
        public void testAddStudentWhenCourseIsFull() {
            for (int i = 0; i < 30; i++) {
                course.enrollStudent();
            }
            Student waitingStudent = createStudent(1);

            course.addToWaitlist(waitingStudent);

            assertTrue(course.isFull());
            assertEquals(1, course.getWaitlistSize());
            assertTrue(course.getWaitlist().contains(waitingStudent));
        }

        @Test
        @DisplayName("Should preserve waitlist FIFO order")
        public void testPreserveWaitlistOrder() {
            Student first = createStudent(1);
            Student second = createStudent(2);
            Student third = createStudent(3);

            course.addToWaitlist(first);
            course.addToWaitlist(second);
            course.addToWaitlist(third);

            assertEquals(first, course.getWaitlist().get(0));
            assertEquals(second, course.getWaitlist().get(1));
            assertEquals(third, course.getWaitlist().get(2));
        }

        @Test
        @DisplayName("Should move the first waitlisted student to enrolled")
        public void testMoveFromWaitlistToEnrolled() {
            course = new Course("CS102", "Java", 3, "Dr. Smith", 1);
            course.enrollStudent();
            Student waitingStudent = createStudent(1);
            course.addToWaitlist(waitingStudent);

            assertTrue(course.unenrollStudent());
            assertTrue(course.enrollNextFromWaitlist());

            assertEquals(1, course.getEnrolledStudents());
            assertEquals(0, course.getWaitlistSize());
            assertTrue(course.isFull());
        }

        @Test
        @DisplayName("Should remove the first student after moving from waitlist")
        public void testRemoveMovedStudentFromWaitlist() {
            course = new Course("CS103", "Java", 3, "Dr. Smith", 2);
            course.enrollStudent();
            course.enrollStudent();
            Student first = createStudent(1);
            Student second = createStudent(2);
            course.addToWaitlist(first);
            course.addToWaitlist(second);

            course.unenrollStudent();
            assertTrue(course.enrollNextFromWaitlist());

            assertFalse(course.getWaitlist().contains(first));
            assertTrue(course.getWaitlist().contains(second));
        }

        @Test
        @DisplayName("Should limit waitlist to course capacity")
        public void testLimitWaitlistCapacity() {
            for (int i = 1; i <= 31; i++) {
                course.addToWaitlist(createStudent(i));
            }

            assertEquals(30, course.getWaitlistSize());
        }

        @Test
        @DisplayName("Should not add a duplicate student")
        public void testNotAddDuplicateStudent() {
            Student waitingStudent = createStudent(1);

            course.addToWaitlist(waitingStudent);
            course.addToWaitlist(waitingStudent);

            assertEquals(1, course.getWaitlistSize());
        }

        @Test
        @DisplayName("Should reject null waitlist students")
        public void testRejectNullStudent() {
            assertThrows(IllegalArgumentException.class,
                    () -> course.addToWaitlist(null));
        }
    }

    @Nested
    @DisplayName("RepeatedEnrollmentTests")
    class RepeatedEnrollmentTests {

        @RepeatedTest(10)
        @DisplayName("Should not exceed capacity during concurrent enrollments")
        public void testRespectCapacityDuringConcurrentEnrollments() {
            Course smallCourse = new Course("CS200", "Concurrent", 3,
                    "Dr. Smith", 10);
            IntStream.range(0, 40)
                    .parallel()
                    .forEach(i -> smallCourse.enrollStudent());

            assertEquals(10, smallCourse.getEnrolledStudents());
            assertEquals(0, smallCourse.getAvailableSeats());
        }

        @RepeatedTest(10)
        @DisplayName("Should remain consistent after repeated enrollments")
        public void testRemainConsistentAfterRepeatedEnrollments() {
            IntStream.range(0, 30)
                    .parallel()
                    .forEach(i -> course.enrollStudent());

            assertEquals(30, course.getEnrolledStudents());
            assertEquals(0, course.getAvailableSeats());
            assertTrue(course.isFull());
        }

        @RepeatedTest(10)
        @DisplayName("Should reject repeated enrollments after reaching capacity")
        public void testRejectEnrollmentsAfterCapacity() {
            IntStream.range(0, 35)
                    .parallel()
                    .forEach(i -> course.enrollStudent());

            assertEquals(30, course.getEnrolledStudents());
            assertTrue(course.isFull());
        }

        @RepeatedTest(10)
        @DisplayName("Should support repeated enrollment and drop cycles")
        public void testEnrollmentDropCycles() {
            for (int i = 0; i < 10; i++) {
                assertTrue(course.enrollStudent());
                assertTrue(course.unenrollStudent());
            }

            assertEquals(0, course.getEnrolledStudents());
            assertEquals(30, course.getAvailableSeats());
            assertFalse(course.isFull());
        }

        @RepeatedTest(10)
        @DisplayName("Should stay consistent during concurrent enrollment and drops")
        public void testConcurrentEnrollmentAndDropsRemainConsistent() {
            Course smallCourse = new Course("CS201", "Concurrent", 3,
                    "Dr. Smith", 20);
            IntStream.range(0, 20)
                    .parallel()
                    .forEach(i -> smallCourse.enrollStudent());
            assertEquals(20, smallCourse.getEnrolledStudents());

            IntStream.range(0, 20)
                    .parallel()
                    .forEach(i -> smallCourse.unenrollStudent());
            assertEquals(0, smallCourse.getEnrolledStudents());
            assertEquals(20, smallCourse.getAvailableSeats());
        }
    }
}
