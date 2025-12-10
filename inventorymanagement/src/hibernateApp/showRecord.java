/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hibernateApp;

import hib.beans.Inventory;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class showRecord 
{
    public static void main(String[] args) {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        
        Criteria crit= session.createCriteria(Inventory.class);
         List<Inventory> data = crit.list();
        if (data.isEmpty()) {
            System.out.println("Record Not Found");
        } else {
            for (Inventory cmp : data) {
                System.out.println(cmp);
            }
        }
    }
  
}
