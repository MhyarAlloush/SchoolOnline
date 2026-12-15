
package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Course class demonstrating:
 * - Encapsulation
 * - Validation
 * - Object equality
 */
public class Course {
    private String courseId;
    private String courseName;
    private int credits;
    private String instructor;
    private int maxCapacity = 30;
    private List<Student> enrolledStudents = new ArrayList<>();
    private List<Student> waitlist = new ArrayList<>();

    public Course(String courseId, String courseName, int credits,
                  String instructor, int maxCapacity) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
        this.instructor = instructor;
        this.maxCapacity = maxCapacity;
    }

    public Course(String courseId, String courseName, int credits,
                  String instructor) {
        this(courseId, courseName, credits, instructor, 30);
    }

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCredits() {
        return credits;
    }

    public String getInstructor() {
        return instructor;
    }
    public int getMaxStudents() {
        return maxCapacity;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public synchronized int getEnrolledStudents() {
        return enrolledStudents.size();
    }

    public synchronized List<Student> getEnrolledStudentList() {
        return new ArrayList<>(enrolledStudents);
    }

    public synchronized List<Student> getWaitlist() {
        return new ArrayList<>(waitlist);
    }

    public synchronized int getAvailableSeats() {
        return maxCapacity - enrolledStudents.size();
    }

    public synchronized boolean isFull() {
        return enrolledStudents.size() >= maxCapacity;
    }

    public synchronized boolean enrollStudent() {
        if (isFull()) {
            return false;
        }
        enrolledStudents.add(new Student(
                "ANONYMOUS-" + (enrolledStudents.size() + 1),
                "Anonymous Student",
                "anonymous" + (enrolledStudents.size() + 1) + "@example.com"
        ));
        return true;
    }

    public synchronized boolean enrollStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (isFull() || enrolledStudents.contains(student)) {
            return false;
        }
        enrolledStudents.add(student);
        waitlist.remove(student);
        return true;
    }

    public synchronized boolean unenrollStudent() {
        if (enrolledStudents.isEmpty()) {
            return false;
        }
        enrolledStudents.remove(enrolledStudents.size() - 1);
        return true;
    }

    public synchronized boolean unenrollStudent(Student student) {
        if (student == null) {
            return false;
        }
        return enrolledStudents.remove(student);
    }

    public synchronized void addToWaitlist(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        if (waitlist.size() < maxCapacity && !waitlist.contains(student)) {
            waitlist.add(student);
        }
    }

    public synchronized int getWaitlistSize() {
        return waitlist.size();
    }

    public synchronized boolean enrollNextFromWaitlist() {
        if (waitlist.isEmpty() || isFull()) {
            return false;
        }

        Student nextStudent = waitlist.remove(0);
        enrolledStudents.add(nextStudent);
        return true;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    @Override
    public String toString() {
        return String.format(
            "Course{id='%s', name='%s', credits=%d, instructor='%s', enrolled=%d/%d}",
            courseId, courseName, credits, instructor,
            enrolledStudents.size(), maxCapacity
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Course course = (Course) o;
        return Objects.equals(courseId, course.courseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }
}
