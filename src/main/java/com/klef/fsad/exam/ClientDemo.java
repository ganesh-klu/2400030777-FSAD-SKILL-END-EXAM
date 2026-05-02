package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        session.beginTransaction();

        Project p = new Project("Hibernate Project","Demo",new Date(),"Completed");
        int id = (int) session.save(p);

        session.getTransaction().commit();
        System.out.println("Inserted ID: " + id);

        Project proj = session.get(Project.class, id);

        if(proj != null)
        {
            System.out.println(proj.getName() + " " + proj.getStatus());
        }

        session.close();
        sf.close();
    }
}
