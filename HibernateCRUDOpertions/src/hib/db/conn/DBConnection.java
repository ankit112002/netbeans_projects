package hib.db.conn;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class DBConnection {

    static SessionFactory sessionfactory=null;

    static {
        sessionfactory = new Configuration().configure().buildSessionFactory();
    }

    public static SessionFactory getDBConnection() {
        if (sessionfactory.isClosed()) {
            sessionfactory = new Configuration().configure().buildSessionFactory();
        }
        return sessionfactory;
    }

}
