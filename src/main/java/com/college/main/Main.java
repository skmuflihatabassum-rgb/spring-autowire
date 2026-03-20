package com.college.main;

import com.college.config.AppConfig;
import com.college.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        // ===== METHOD 1: Annotation-based Configuration =====
        System.out.println("========================================");
        System.out.println("  ANNOTATION-BASED @Autowired DEMO");
        System.out.println("========================================");

        AnnotationConfigApplicationContext annotationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Student s1 = annotationContext.getBean(Student.class);
        System.out.println(s1);
        annotationContext.close();

        // ===== METHOD 2: XML-based Configuration =====
        System.out.println("\n========================================");
        System.out.println("  XML-BASED @Autowired DEMO");
        System.out.println("========================================");

        ApplicationContext xmlContext =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        Student s2 = xmlContext.getBean(Student.class);
        System.out.println(s2);
        ((ClassPathXmlApplicationContext) xmlContext).close();
    }
}