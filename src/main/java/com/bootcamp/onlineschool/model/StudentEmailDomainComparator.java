package com.bootcamp.onlineschool.model;
import java.util.Comparator;

public class StudentEmailDomainComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        String domain1 = getEmailDomain(s1.getEmail());
        String domain2 = getEmailDomain(s2.getEmail());
        int comparison = domain1.compareToIgnoreCase(domain2);
        if (comparison != 0) {
            return comparison;
        }
        return s1.getName().compareToIgnoreCase(s2.getName());

    }

    private String getEmailDomain(String email) {
        int atIndex = email.lastIndexOf('@');
        if (atIndex != -1 && atIndex < email.length() - 1) {
            return email.substring(atIndex + 1);
        }
        return "";
    }
    

     
}
