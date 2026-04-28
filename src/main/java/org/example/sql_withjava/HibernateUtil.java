package org.example.sql_withjava;

import org.example.sql_withjava.Model.Book;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static final SessionFactory sf = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Book.class).buildSessionFactory();

    public static SessionFactory getSessionFactory() {
        return sf;
    }

    public static void shutdown() {
        sf.close();
    }
}
