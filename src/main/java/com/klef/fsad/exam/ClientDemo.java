package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Date;
import java.util.Scanner;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
    	Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Inventory.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert Record");
        System.out.println("2. Delete Record");
        int choice = sc.nextInt();

        Transaction tx = session.beginTransaction();

        if(choice == 1)
        {
            Inventory inv = new Inventory();

            sc.nextLine();
            System.out.println("Enter Name");
            inv.setName(sc.nextLine());

            System.out.println("Enter Description");
            inv.setDescription(sc.nextLine());

            inv.setDate(new Date());

            System.out.println("Enter Status");
            inv.setStatus(sc.nextLine());

            session.persist(inv);
            System.out.println("Record Inserted Successfully");
        }
        else if(choice == 2)
        {
            System.out.println("Enter ID to Delete");
            int id = sc.nextInt();

            Inventory inv = session.get(Inventory.class, id);

            if(inv != null)
            {
                session.remove(inv);
                System.out.println("Record Deleted Successfully");
            }
            else
            {
                System.out.println("Record Not Found");
            }
        }

        tx.commit();
        session.close();
        factory.close();
        sc.close();
    }
}