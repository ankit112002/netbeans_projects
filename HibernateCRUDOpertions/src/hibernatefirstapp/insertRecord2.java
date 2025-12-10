/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hibernatefirstapp;

import hib.beans.Company;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class insertRecord2 {

    public static void main(String[] args) {

//        Configuration config = new Configuration();
//        Configuration config1 = config.configure();
//        SessionFactory sf = config1.buildSessionFactory();
//        Session session = sf.openSession();
//        Transaction tx = session.beginTransaction();
        //or
        Session session = new Configuration().configure().buildSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Scanner sc = new Scanner(System.in);
        System.out.println("How Many Records Do You Want To Insert In Company");
        int totalRecords = sc.nextInt();

        for (int i = 0; i < totalRecords; i++) {
            System.out.println("Enter registration no");
            int registrationNo = sc.nextInt();
            System.out.println("Enter Company Name");
            String cmpName = sc.next();
            System.out.println("Enter Address");
            String address = sc.next();
            System.out.println("Enter city");
            String city = sc.next();
            System.out.println("Enter Contact No");
            long contactNo = sc.nextLong();
            System.out.println("Enter platform");
            String platform = sc.next();
            System.out.println("Enter Turn Over");
            float turnOver = sc.nextFloat();
            System.out.println("Enter Rank");
            int rank = sc.nextInt();
            System.out.println("Enter Technologies");
            String technologies = sc.next();
            System.out.println("Enter total no of branches");
            int totalNoOfBranches = sc.nextInt();

            Company cmp = new Company(registrationNo, cmpName, address, city, contactNo, platform, turnOver, rank, technologies, totalNoOfBranches);
            session.save(cmp);
            tx.commit();
            session.close();
            System.out.println("record Inserted Successfully");

        }

    }
}
