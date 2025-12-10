
package hibernatefirstapp;

import hib.beans.Company;
import hib.db.conn.DBConnection;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;


public class ShowAllRecordWithRestrictions 
{
    public static void main(String[] args) {
        SessionFactory sf= DBConnection.getDBConnection();
        Session session= sf.openSession();
        Transaction tx=session.beginTransaction();
        
        Criteria crit= session.createCriteria(Company.class);
        //crit.add(Restrictions.eq("city", "indore"));
        //crit.add(Restrictions.eq("technology", "java"));
        //crit.add(Restrictions.and(Restrictions.eq("city", "indore"), Restrictions.eq("technology", "java")));
        //crit.add(Restrictions.or(Restrictions.eq("city", "indore"), Restrictions.eq("technology", "java" )));
        //crit.add(Restrictions.like("cmpName", "a%"));
        //crit.add(Restrictions.like("cmpName", "%s"));
        //crit.add(Restrictions.like("cmpName", "a%z"));
        //crit.add(Restrictions.and(Restrictions.or(Restrictions.eq("city", "indore"), Restrictions.eq("technology", "java")), Restrictions.le("rank", 50)));
        crit.add(Restrictions.and(Restrictions.and(Restrictions.and(Restrictions.eq("platform", "product"), Restrictions.gt("totalBranches", 10)), Restrictions.eq("technology", "java")), Restrictions.eq("city", "indore")));
       // crit.add(Restrictions.and(Restrictions.or(Restrictions.ge("turnOver", 1.0f), Restrictions.eq("rank", 1)), Restrictions.eq("technology", "pythan")));
        
        List<Company> data= crit.list();
        if(data.isEmpty())
        {
            System.out.println("Record Not found");
        }else
        {
            for(Company cmp:data)
            {
                System.out.println(cmp);
                
            }
        }
    }
 
}
