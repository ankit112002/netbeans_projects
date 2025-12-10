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

/**
 *
 * @author ankitporwal
 */
public class insertRecord {

    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter Product Id :-");
        String pid = sc.next();
        System.out.println("Please Enter Product Name :-");
        String pname = sc.next();
        System.out.println("Please Enter Product Price :-");
        float price = sc.nextFloat();
        System.out.println("Please Enter Product Category :-");
        String category = sc.next();
        System.out.println("Please Enter Product Quantity :-");
        int quantity=sc.nextInt();
        
        Inventory data=new Inventory(pid,pname,price,category,quantity);
        session.save(data);
        tx.commit();
        session.close();
        System.out.println("record Inserted Successfully");

    }

}
