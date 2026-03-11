package com.klef.fsad.exam.HibernateShipmentDemo;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {
    public static void main(String[] args) {
        // Load Hibernate configuration
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        // Insert record
        insertShipment(factory);

        // Delete record by ID using HQL
        deleteShipment(factory, 1); // Example: delete shipment with ID=1

        factory.close();
    }

    private static void insertShipment(SessionFactory factory) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Shipment shipment = new Shipment();
        shipment.setName("Electronics");
        shipment.setDate(new Date());
        shipment.setStatus("Dispatched");
        shipment.setDestination("Hyderabad");
        shipment.setWeight(120.5);

        session.persist(shipment);

        tx.commit();
        session.close();

        System.out.println("Shipment record inserted successfully!");
    }

    private static void deleteShipment(SessionFactory factory, int shipmentId) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        String hql = "DELETE FROM Shipment s WHERE s.id = :sid";
        Query<?> query = session.createQuery(hql);
        query.setParameter("sid", shipmentId);

        int result = query.executeUpdate();

        tx.commit();
        session.close();

        if (result > 0) {
            System.out.println("Shipment with ID " + shipmentId + " deleted successfully!");
        } else {
            System.out.println("No shipment found with ID " + shipmentId);
        }
    }
}
