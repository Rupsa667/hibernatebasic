package com.example;

import com.example.config.HibernateConfig;
import com.example.entity.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class Test {
    static void main() {
        IO.println("hello world");

        //GET THE SESSIONFACTORY OBJECT
        SessionFactory sc= HibernateConfig.getSessionFactory();
        IO.println("got a session factory"+sc);
        //FROM THE SESSIONFACTORY OBTAIN ONE SESSION OBJECT
        Session s = sc.openSession();
        IO.println("got a session object "+s);

        Student rupsa=(Student)s.getReference(Student.class,1);
        IO.println("got a session object "+rupsa);

//        Student student = new Student();
//        //student.setRollno(10);
//        student.setName("Rupsa");
//        student.setDegree("CSE");
//        student.setMobileno(1234);

        //NOW START A TRANSACTION OBJECT
//        Transaction tx = s.beginTransaction();
//        s.persist(student);//THIS WILL GENERATE THE INSERTB SQL PREPAREDSTATEMENT SQL
//        Student student1 = new Student();
//        student1.setName("Srija");
//        student1.setDegree("ECE");
//        student1.setMobileno(5678);
//        s.persist(student1);
//
//        Student student2 = new Student();
//        student2.setName("Sreee");
//        student2.setDegree("MTECH");
//        student2.setMobileno(8769);
//        s.persist(student2);
//
//        tx.commit();
        s.close();
        IO.println("SOB SES");
    }
}
