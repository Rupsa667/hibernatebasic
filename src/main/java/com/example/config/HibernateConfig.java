package com.example.config;

import com.example.entity.Student;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.util.Properties;

public class HibernateConfig {
    private static SessionFactory sessionFactory;
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            Configuration configuration = new Configuration();
            Properties prop = new Properties();
            prop.put(Environment.JAKARTA_JDBC_DRIVER, "oracle.jdbc.OracleDriver");
            prop.put(Environment.JAKARTA_JDBC_URL, "jdbc:oracle:thin:@localhost:1521:XE");
            prop.put(Environment.JAKARTA_JDBC_USER, "c##scott");
            prop.put(Environment.JAKARTA_JDBC_PASSWORD,"lion");
            prop.put(Environment.SHOW_SQL, "true");
            prop.put(Environment.HBM2DDL_AUTO, "update");
            configuration.setProperties(prop);
            configuration.addAnnotatedClass(Student.class);
            sessionFactory = configuration.buildSessionFactory();
        }
        return sessionFactory;
    }

}
