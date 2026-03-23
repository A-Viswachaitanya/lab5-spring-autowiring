package com.college.main;

import com.college.entity.Student;
import com.college.entity.Certification;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        
    
        Student student = (Student) context.getBean("student");
        
        student.setId(32750);
        student.setName("Viswa");
        student.setGender("Male");
        
        Certification cert = student.getCertification();
        if (cert != null) {
            cert.setId(5001);
            cert.setName("FSAD Certification");
            cert.setDateOfCompletion("2024-03-03");
        }
        
        student.displayDetails();
    }
}
