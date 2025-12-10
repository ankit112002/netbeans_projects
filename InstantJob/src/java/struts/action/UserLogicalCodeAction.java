
package struts.action;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import hib.beans.User;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;


public class UserLogicalCodeAction extends ActionSupport implements ModelDriven<User>
{
   User user=new User();

    @Override
    public User getModel() 
    {
        return user;
    }

    @Override
    public String execute() throws Exception {
        SessionFactory sf=new Configuration().configure().buildSessionFactory();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();
        session.save(user);
        tx.commit();
        session.close();
        return SUCCESS;
    }
    public String passchange() throws Exception
    {
        SessionFactory sf=new Configuration().configure().buildSessionFactory();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();
        Criteria crit=session.createCriteria(User.class);
        crit.add(Restrictions.and(Restrictions.eq("userid", user.getUserid()), Restrictions.eq("password", user.getPassword())));
        List<User>data= crit.list();
        if(data.isEmpty())
            return ERROR;
        else
        {
          User user1=(User)session.get(User.class, user.getUserid());
          user1.setPassword(user.getNpassword());
          session.update(user1);
          tx.commit();
          session.close();
          
        }
            return SUCCESS;
    }
    
    public String login() throws Exception
    {
        SessionFactory sf=new Configuration().configure().buildSessionFactory();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();
        Criteria crit=session.createCriteria(User.class);
        crit.add(Restrictions.and(Restrictions.eq("userid", user.getUserid()), Restrictions.eq("password", user.getPassword())));
        List<User>data= crit.list();
        if(data.isEmpty())
            return ERROR;
        else
            return SUCCESS;
    }
   public String delete()throws Exception
    {
        SessionFactory sf=new Configuration().configure().buildSessionFactory();
        Session session=sf.openSession();
        Transaction tx=session.beginTransaction();
        Criteria crit=session.createCriteria(User.class);
        crit.add(Restrictions.and(Restrictions.eq("userid", user.getUserid()), Restrictions.eq("password", user.getPassword())));
        List<User>data= crit.list();
        if(data.isEmpty())
            return ERROR;
        else
        { 
          User user1=(User)session.get(User.class, user.getUserid());
          session.delete(user1);
          tx.commit();
        }
            return SUCCESS;
    }
   
}
