package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.query.Query;
import java.util.*;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();

        // INSERT OPERATION
        Transaction tx = session.beginTransaction();

        Invoice inv = new Invoice();
        inv.setName("Manoj");
        inv.setDate(new Date());
        inv.setStatus("PAID");

        session.save(inv);

        tx.commit();

        // FETCH ALL RECORDS USING HQL
        session.beginTransaction();

        Query<Invoice> query = session.createQuery("from Invoice", Invoice.class);
        List<Invoice> list = query.list();

        for(Invoice i : list) 
        {
            System.out.println(i.getId()+" "+i.getName()+" "+i.getStatus());
        }

        session.getTransaction().commit();
        session.close();
    }
}