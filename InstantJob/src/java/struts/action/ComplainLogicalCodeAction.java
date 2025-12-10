
package struts.action;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import hib.beans.Complain;
import java.text.DateFormat;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class ComplainLogicalCodeAction extends ActionSupport implements ModelDriven<Complain>
{
    Complain complain=new Complain(); 
    @Override
    public Complain getModel() 
    {
        return complain;
    }

    @Override
    public String execute() throws Exception {
        SessionFactory sf=new Configuration().configure().buildSessionFactory();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();
        Date date=new Date();
        DateFormat df=DateFormat.getDateInstance(DateFormat.FULL);
        complain.setDate(""+df.format(date));
        complain.setStatus("under process");
        session.save(complain);
        tx.commit();
        session.close();
        return SUCCESS;
    }
    
    
    
}
