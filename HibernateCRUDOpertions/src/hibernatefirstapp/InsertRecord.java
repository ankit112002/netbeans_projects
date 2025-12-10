package hibernatefirstapp;


import hib.beans.Company;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertRecord {

    public static void main(String[] args) {
        Configuration config = new Configuration();
        Configuration config1 = config.configure();

        SessionFactory sf = config1.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Company cmp = new Company(16, "amazon", "NDR", "usa", 848912345, "product", 9462.36f, 1 , "java", 100);
        session.save(cmp);
         Company cmp1 = new Company(17, "genesis", "SDR", "indore", 816394245, "telecom", 9862.36f, 61 , "pythan", 80);
        session.save(cmp1);
         Company cmp2 = new Company(18, "webkrops", "park road", "indore", 482122345, "service", 47262.36f, 35 , "java", 50);
        session.save(cmp2);
         Company cmp3 = new Company(19, "techno", "ncr", "delhi", 844142345, "product", 462.36f, 76 , "dot net", 30);
        session.save(cmp3);
        tx.commit();
        session.close();
        System.out.println("record Inserted Successfully");

    }

}
