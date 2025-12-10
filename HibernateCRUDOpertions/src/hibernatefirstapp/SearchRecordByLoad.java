package hibernatefirstapp;

import hib.beans.Company;
import hib.db.conn.DBConnection;
import java.util.Scanner;
import org.hibernate.ObjectNotFoundException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class SearchRecordByLoad {

    public static void main(String[] args) {
        SessionFactory sf = DBConnection.getDBConnection();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Registration Number");
        int registrationNo = sc.nextInt();
        try {
            Company cmp = (Company) session.load(Company.class, registrationNo);
            System.out.println(cmp);
        } catch (ObjectNotFoundException e) {
            System.out.println("No Record Found");
        }
    }

}
