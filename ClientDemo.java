package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;

/**
 * ClientDemo – demonstrates Hibernate persistent-object operations
 * on the Supplier entity.
 *
 * Operations implemented:
 *   I.  insertSupplier()  – Insert a new Supplier record
 *   II. updateSupplier()  – Update Name and/or Status by ID
 *
 * Package : com.klef.fsad.exam
 * Database: fsadendexam
 */
public class ClientDemo {

    // ----------------------------------------------------------------
    // Shared SessionFactory (created once, reused across operations)
    // ----------------------------------------------------------------

    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            return new Configuration()
                    .configure("hibernate.cfg.xml")   // reads from classpath
                    .buildSessionFactory();
        } catch (Exception ex) {
            System.err.println("SessionFactory creation failed: " + ex.getMessage());
            throw new ExceptionInInitializerError(ex);
        }
    }

    // ================================================================
    // I.  INSERT a new Supplier record
    // ================================================================

    /**
     * Persists a new {@link Supplier} object to the database.
     *
     * @return the auto-generated ID of the inserted record
     */
    public static int insertSupplier() {

        Supplier supplier = new Supplier(
                "Tech Supplies Pvt Ltd",                   // name
                "Supplier of electronic components",       // description
                LocalDate.of(2024, 6, 15),                 // date
                "Active",                                  // status
                "techsupplies@example.com",                // email
                "+91-9876543210",                          // phone
                "Hyderabad"                                // location
        );

        Session     session     = sessionFactory.openSession();
        Transaction transaction = null;
        int generatedId         = 0;

        try {
            transaction = session.beginTransaction();

            generatedId = (int) session.save(supplier);   // persist & get PK

            transaction.commit();
            System.out.println("-----------------------------------------------");
            System.out.println("  INSERT SUCCESSFUL");
            System.out.println("  New Supplier ID : " + generatedId);
            System.out.println("  Record          : " + supplier);
            System.out.println("-----------------------------------------------");

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("INSERT failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }

        return generatedId;
    }

    // ================================================================
    // II.  UPDATE Name and Status by ID
    // ================================================================

    /**
     * Loads an existing {@link Supplier} by {@code id} and updates
     * its {@code name} and {@code status} fields.
     *
     * @param id        the primary key of the supplier to update
     * @param newName   the new supplier name
     * @param newStatus the new status value (e.g. "Inactive")
     */
    public static void updateSupplier(int id, String newName, String newStatus) {

        Session     session     = sessionFactory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            // Load the persistent object by primary key
            Supplier supplier = session.get(Supplier.class, id);

            if (supplier == null) {
                System.out.println("No Supplier found with ID: " + id);
                return;
            }

            System.out.println("Before Update: " + supplier);

            // Modify the desired fields
            supplier.setName(newName);
            supplier.setStatus(newStatus);

            // session.update(supplier);  // explicit call – optional since
            //                            // object is already in persistent state

            transaction.commit();

            System.out.println("-----------------------------------------------");
            System.out.println("  UPDATE SUCCESSFUL");
            System.out.println("  After  Update : " + supplier);
            System.out.println("-----------------------------------------------");

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("UPDATE failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ================================================================
    // main – entry point
    // ================================================================

    public static void main(String[] args) {

        System.out.println("=================================================");
        System.out.println("  Hibernate Supplier Demo – fsadendexam");
        System.out.println("=================================================");

        // ----- I. Insert a new record -----
        System.out.println("\n[Operation I] Inserting a new Supplier record...\n");
        int newId = insertSupplier();

        // ----- II. Update the record just inserted -----
        if (newId > 0) {
            System.out.println("\n[Operation II] Updating Supplier with ID = " + newId + "...\n");
            updateSupplier(newId, "Tech Supplies Global Ltd", "Inactive");
        }

        // ----- Close the SessionFactory -----
        sessionFactory.close();
        System.out.println("\n=================================================");
        System.out.println("  Demo Complete.");
        System.out.println("=================================================");
    }
}
