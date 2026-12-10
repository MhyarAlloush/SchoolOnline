package com.bootcamp.onlineschool.model;
import java.util.Comparator;

public class StudentGpaNameComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2){
        int gpaResult = Double.compare(s2.getGpa(), s1.getGpa());
        if(gpaResult!=0){
            return gpaResult;
        }
        return s1.getName().compareToIgnoreCase(s2.getName());
    }

}
