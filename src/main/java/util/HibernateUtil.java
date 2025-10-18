package util;

import entities.Machine;
import entities.Salle;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import java.util.Properties;

public class HibernateUtil {

    private static final SessionFactory sessionFactory;

    static {
        try {
            Configuration configuration = new Configuration();
            try {
                configuration.configure(); // try to load hibernate.cfg.xml from classpath
            } catch (Exception cfgEx) {
                Properties props = new Properties();
                props.put("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
                props.put("hibernate.connection.driver_class", "org.h2.Driver");
                props.put("hibernate.connection.url", "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1");
                props.put("hibernate.connection.username", "sa");
                props.put("hibernate.connection.password", "");
                props.put("hibernate.hbm2ddl.auto", "create-drop");
                props.put("hibernate.show_sql", "false");
                configuration.setProperties(props);
                configuration.addAnnotatedClass(Salle.class);
                configuration.addAnnotatedClass(Machine.class);
            }

            ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                    .applySettings(configuration.getProperties()).build();
            sessionFactory = configuration.buildSessionFactory(serviceRegistry);
        } catch (Throwable ex) {
            System.err.println("Failed to create SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}
