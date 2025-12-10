package hibernatefirstapp;

import hib.beans.Company;
import hib.db.conn.DBConnection;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class deleteRecord {

    public static void main(String[] args) {
        SessionFactory sf = DBConnection.getDBConnection();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter registration no");
        int registrationNo = sc.nextInt();
        //To get primary key to use get method its return object
        Company cmp1 = (Company) session.get(Company.class, registrationNo);
        if (cmp1 == null) {
            System.out.println("No Record Found To Delete");
        } else {


            //Company cmp = new Company(registrationNo, cmpName, address, city, contactNo, platform, turnOver, rank, technologies, totalNoOfBranches);
            session.delete(cmp1);
            tx.commit();
            session.close();
            System.out.println("record deleted Successfully");

        }

    }

}
