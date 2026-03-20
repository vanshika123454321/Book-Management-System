package com.example;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        // Create SessionFactory
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Book.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        // Start transaction
        session.beginTransaction();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Book Title to Search:");
        String title = sc.nextLine();

        String hql = "FROM Book WHERE title LIKE :t";

        Query<Book> query = session.createQuery(hql, Book.class);
        query.setParameter("t", "%" + title + "%");

        List<Book> books = query.list();

        if (books.isEmpty()) {
            System.out.println("No book found.");
        } 
        else {
            for (Book b : books) {
                System.out.println("ID: " + b.getId());
                System.out.println("Title: " + b.getTitle());
                System.out.println("Author: " + b.getAuthor());
                System.out.println("Price: " + b.getPrice());
                System.out.println("--------------------");
            }
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
        sc.close();
    }
}