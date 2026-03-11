package com.klef.fsad.exam;

import java.util.Date;

import org.hibernate.cfg.Configuration;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Inventory inv = new Inventory();
        inv.setName("Laptop");
        inv.setDescription("Dell Laptop");
        inv.setDate(new Date());
        inv.setStatus("Available");
        inv.setQuantity(5);

        session.save(inv);
        System.out.println("Record Inserted");

        tx.commit();

        Transaction tx2 = session.beginTransaction();

        Inventory obj = session.get(Inventory.class, inv.getId());

        if(obj!=null)
        {
            session.delete(obj);
            System.out.println("Record Deleted");
        }

        tx2.commit();

        session.close();
        sf.close();
    }
}