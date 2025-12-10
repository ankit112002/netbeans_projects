/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hibernateApp;

import hib.beans.Inventory;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class deleteRecord {

    public static void main(String[] args) {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);
        System.out.println("enter pid :-");
        String pid = sc.next();
        Inventory data1 = (Inventory) session.get(Inventory.class, pid);
        if (data1 == null) {
            System.out.println("Record Not Found");
        } else {

            session.delete(data1);
            tx.commit();
            session.close();
            System.out.println("record deleted Successfully");

        }
    }

}
