
package hibernatefirstapp;

import hib.beans.Company;
import hib.db.conn.DBConnection;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class updateRecord 
{
    public static void main(String[] args) {
        SessionFactory sf= DBConnection.getDBConnection();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter registration no");
        int registrationNo = sc.nextInt();
        //To get primary key to use get method its return object
        Company cmp1 = (Company) session.get(Company.class, registrationNo);
        if(cmp1 == null){
            System.out.println("No Record Found To Update ");
        }else{
            System.out.println(cmp1);
            System.out.println("Enter The Updated Record");
            String uCmpName=sc.next();
            cmp1.setCity(uCmpName);
            session.update(cmp1);
            tx.commit();
            session.close();
            System.out.println("Record Updated Successfully");
        }
    }
}
