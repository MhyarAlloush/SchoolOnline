package com.bootcamp.onlineschool.model;
import java.util.ArrayList;
import java.util.List;
public class Teacher {
    String id;
    String name;
    String email;
    String department;
    double yearsOfExperience;
    List<String> courses;


    public Teacher(String id, String name, String email, String department, double yearsOfExperience, List<String> courses) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email must contain '@'");
        }
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience cannot be negative");
        }

        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.yearsOfExperience = yearsOfExperience;
        this.courses = new ArrayList<>(courses);
    }
    public void addCourse(String course){
        if(course==null || course.isBlank()){
            throw new IllegalArgumentException("Course can't be empty");
        }
          if(courses.contains(course)){
            throw new IllegalArgumentException("Course already listed");
        }
        courses.add(course);
    }
    public void removeCourse(String course){
        if(course==null || course.isBlank()){
            throw new IllegalArgumentException("Course can't be empty");
        }
        if(!courses.contains(course)){
            throw new IllegalArgumentException("Course isn't listed");
        }
      
        courses.remove(course);
    }
    public int getCourseCount(){
        return courses.size();
    }
    public boolean isExperienced(){
        if(this.yearsOfExperience>=5){
            return true;
        }
        return false;
    }

}
