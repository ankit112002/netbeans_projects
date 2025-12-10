
package struts.action;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import hib.beans.Auth;
import hib.beans.User;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;


public class AuthLogicalCodeAction extends ActionSupport implements ModelDriven<Auth>
{
    Auth auth=new Auth();
    @Override
    public Auth getModel() 
    {
        return auth;
    }

    @Override
    public String execute() throws Exception {
        SessionFactory sf=new Configuration().configure().buildSessionFactory();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();
        session.save(auth);
        tx.commit();
        session.close();
        return SUCCESS;
    }
    public String authpasschange() throws Exception
    {
        SessionFactory sf=new Configuration().configure().buildSessionFactory();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();
        Criteria crit=session.createCriteria(Auth.class);
        crit.add(Restrictions.and(Restrictions.eq("regNo", auth.getRegNo()), Restrictions.eq("password", auth.getPassword())));
        List<Auth>data= crit.list();
        if(data.isEmpty())
            return ERROR;
        else
        {
          Auth auth1=(Auth)session.get(Auth.class, auth.getRegNo());
          auth1.setPassword(auth.getNpassword());
          session.update(auth1);
          tx.commit();
          session.close();
          
        }
            return SUCCESS;
    }
    
    public String signin() throws Exception
    {
        SessionFactory sf=new Configuration().configure().buildSessionFactory();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();
        Criteria crit=session.createCriteria(Auth.class);
        crit.add(Restrictions.and(Restrictions.eq("regNo", auth.getRegNo()), Restrictions.eq("password", auth.getPassword())));
        List<Auth>data= crit.list();
        if(data.isEmpty())
            return ERROR;
        else
            return SUCCESS;
    }
   public String authdelete()throws Exception
    {
        SessionFactory sf=new Configuration().configure().buildSessionFactory();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();
        Criteria crit=session.createCriteria(Auth.class);
        crit.add(Restrictions.and(Restrictions.eq("regNo", auth.getRegNo()), Restrictions.eq("password", auth.getPassword())));
        List<Auth>data= crit.list();
        if(data.isEmpty())
            return ERROR;
        else
        { 
          Auth auth1=(Auth)session.get(Auth.class, auth.getRegNo());
          session.delete(auth1);
          tx.commit();
        }
            return SUCCESS;
    }
   
}
