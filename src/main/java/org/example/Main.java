package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Laptop updatedLaptop = new Laptop();
        updatedLaptop.setModel("Inspiron14");
        updatedLaptop.setId(20);
        updatedLaptop.setPrice(80000);
        updatedLaptop.setSSD("1TB");

        Configuration cfg = new Configuration();
        cfg.addAnnotatedClass(org.example.Laptop.class);
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();

        Session session = sf.openSession();

        Transaction transaction =session.beginTransaction();
//        session.persist(laptop1);
//        session.persist(laptop2);


        Laptop existing = session.find(Laptop.class, 20);
        session.remove(existing);

        transaction.commit();

        session.close();

//        Session session1 = sf.openSession();
//        laptop1 = session1.find(Laptop.class, 10);
//        System.out.println(laptop1);

//        session1.close();

        sf.close();
    }
}