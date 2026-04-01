package com.example.HibernateCRUD;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Mobile", "Android Phone", 20000, 25);

        session.save(p1);
        session.save(p2);

        tx.commit();
        session.close();

        System.out.println("CRUD Operations Executed Successfully");
    }
}
