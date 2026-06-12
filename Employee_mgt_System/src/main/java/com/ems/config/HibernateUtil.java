package com.ems.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    static {
        try {
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
//When buildSessionFactory() executes, Hibernate checks the entities and database schema. That's when table creation/update happens.
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}