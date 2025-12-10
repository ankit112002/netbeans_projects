package hibernatefirstapp;

import hib.beans.Company;
import hib.db.conn.DBConnection;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class insertwithSearch {

    public static void main(String[] args) {
        SessionFactory sf = DBConnection.getDBConnection();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter registration no");
        int registrationNo = sc.nextInt();
        //To get primary key to use get method its return object
        Company cmp1 = (Company) session.get(Company.class, registrationNo);
        if (cmp1 != null) {
            System.out.println("Record Are Exits Already");
        } else {

            System.out.println("Enter Company Name");
            String cmpName = sc.next();
            System.out.println("Enter Address");
            String address = sc.next();
            System.out.println("Enter city");
            String city = sc.next();
            System.out.println("Enter Contact No");
            long contactNo = sc.nextLong();
            System.out.println("Enter platform");
            String platform = sc.next();
            System.out.println("Enter Turn Over");
            float turnOver = sc.nextFloat();
            System.out.println("Enter Rank");
            int rank = sc.nextInt();
            System.out.println("Enter Technologies");
            String technologies = sc.next();
            System.out.println("Enter total no of branches");
            int totalNoOfBranches = sc.nextInt();

            Company cmp = new Company(registrationNo, cmpName, address, city, contactNo, platform, turnOver, rank, technologies, totalNoOfBranches);
            session.save(cmp);
            tx.commit();
            session.close();
            System.out.println("record Inserted Successfully");

        }

    }

}
