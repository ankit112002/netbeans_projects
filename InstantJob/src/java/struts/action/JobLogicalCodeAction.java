
package struts.action;

import static com.opensymphony.xwork2.Action.SUCCESS;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import hib.beans.JobDetails;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class JobLogicalCodeAction extends ActionSupport implements ModelDriven<JobDetails>
{
    JobDetails detail=new JobDetails();

    @Override
    public JobDetails getModel() 
    {
        return detail;
    }

    @Override
    public String execute() throws Exception 
    {
        SessionFactory sf=new Configuration().configure().buildSessionFactory();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();
        session.save(detail);
        tx.commit();
        session.close();
        return SUCCESS;
    }
    
    
}
