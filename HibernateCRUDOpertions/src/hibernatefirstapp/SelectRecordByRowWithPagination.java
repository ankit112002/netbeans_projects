package hibernatefirstapp;

import hib.beans.Company;
import hib.db.conn.DBConnection;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class SelectRecordByRowWithPagination {

    public static void main(String[] args) {
        SessionFactory sf = DBConnection.getDBConnection();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Criteria crit = session.createCriteria(Company.class);
        crit.setFirstResult(2);
        crit.setMaxResults(5);

        List<Company> data = crit.list();
        if (data.isEmpty()) {
            System.out.println("Record Not Found");
        } else {
            for (Company cmp : data) {
                System.out.println(cmp);
            }
        }

    }

}
