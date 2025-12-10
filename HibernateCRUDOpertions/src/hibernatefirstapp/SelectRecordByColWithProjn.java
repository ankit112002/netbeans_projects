
package hibernatefirstapp;

import hib.beans.Company;
import hib.db.conn.DBConnection;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;


public class SelectRecordByColWithProjn 
{
    public static void main(String[] args) {
        SessionFactory sf=DBConnection.getDBConnection();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();
        
        Criteria crit=session.createCriteria(Company.class);
        ProjectionList projectionList=Projections.projectionList();
   projectionList.add(Projections.property("regNo"));
          projectionList.add(Projections.property("cmpName"));
   projectionList.add(Projections.property("city"));
   crit.setProjection(projectionList);
    List<Object[]>data=crit.list();
    if(data.isEmpty())
    {
        System.out.println("record not found");
    }
    else{
        for(Object ob[]: data)
        {
            System.out.println(ob[0]+" "+ob[1]+" "+ob[2]);
        } 
    }
        
    }
 
}
