package com.example;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Insert {

   public static void main(String[] args) {

       SessionFactory factory =
               new Configuration()
               .configure("hibernate.cfg.xml")
               .addAnnotatedClass(Book.class)
               .buildSessionFactory();

       Session session = factory.openSession();

       session.beginTransaction();

       Book b1 = new Book("B1", "JK ROWLING", 250.00);

       session.save(b1);
       Book b2 = new Book("B2", "JK ROWLING", 150.00);
       session.save(b2);
       Book b3 = new Book("B3", "DANE BROWN", 200.00);
       session.save(b3);
       Book b4 = new Book("B4", "GEORGE HAMILTON", 350.00);
       session.save(b4);
       Book b5 = new Book("B5", "ALDOUS HUXLEY", 100.00);
       session.save(b5);
       Book b6 = new Book("B6", "HARPER LEE", 450.00);
       session.save(b6);

       User u1 = new User("Rahul","101");
       session.save(u1);

       Issue i1 = new Issue("Rahul","B1",new Date());
       session.save(i1);

       session.getTransaction().commit();

       session.close();
       factory.close();

       System.out.println("Data inserted successfully");

   }
}