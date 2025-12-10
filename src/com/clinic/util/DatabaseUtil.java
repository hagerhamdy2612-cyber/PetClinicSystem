package com.clinic.util;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

/**
 * Database Utility Class
 * Manages EntityManagerFactory and provides EntityManager instances
 */
public class DatabaseUtil {
    
    private static EntityManagerFactory emf;
    
    // Static initializer to create EntityManagerFactory
    static {
        try {
            emf = Persistence.createEntityManagerFactory("PetClinicPU");
            System.out.println("EntityManagerFactory created successfully!");
        } catch (Exception e) {
            System.err.println("Error creating EntityManagerFactory: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Get EntityManager instance
     * @return EntityManager
     */
    public static EntityManager getEntityManager() {
        if (emf == null) {
            throw new IllegalStateException("EntityManagerFactory is not initialized!");
        }
        return emf.createEntityManager();
    }
    
    /**
     * Close EntityManagerFactory
     * Should be called when application shuts down
     */
    public static void closeEntityManagerFactory() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println("EntityManagerFactory closed.");
        }
    }
    
    /**
     * Check if EntityManagerFactory is open
     * @return true if open, false otherwise
     */
    public static boolean isOpen() {
        return emf != null && emf.isOpen();
    }
}