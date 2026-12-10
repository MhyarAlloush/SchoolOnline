package com.bootcamp.onlineschool.model;
import java.util.List;
import java.util.ArrayList;
public class Teacher extends User {
    private String department;
    private List<Course> coursesTaught=new ArrayList<>();

    public Teacher(String teacherId, String name, String email, String department) {
        super(teacherId, name, email);
        this.department = department;
    }

    @Override 
    public String getRole() {
        return "Teacher";
    }

    public void assignCourse(Course course) {
        if (course != null && !coursesTaught.contains(course)) {
            coursesTaught.add(course);
        }
    }
    public void removeCourse(Course course) {
        coursesTaught.remove(course);
    }
    public List<Course> getCoursesTaught() {
        return coursesTaught;
    }
   
    
}
