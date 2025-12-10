
package hibernatefirstapp;

import hib.beans.Company;
import hib.db.conn.DBConnection;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public class ShowAllRecordByQuery 
{
    public static void main(String[] args) {
        SessionFactory sf= DBConnection.getDBConnection();
        Session session= sf.openSession();
        Transaction tx=session.beginTransaction();
        
        Query query=session.createQuery("from Company");
        //select * from tableName-from classname
        List<Company>data = query.list();
        if(data.isEmpty())
        {
            System.out.println("REcord Not Found");
        }
        else{
            for(Company comp:data)
            {
                System.out.println(comp);
            }
        }
    }
  
}
