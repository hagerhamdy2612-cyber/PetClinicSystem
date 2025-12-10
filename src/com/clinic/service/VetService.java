package com.clinic.service;

import com.clinic.entity.Vet;
import com.clinic.util.DatabaseUtil;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

/**
 * Vet Service - CRUD operations for Vet entity
 */
public class VetService {
    
    /**
     * Add a new vet to the database
     * @param vet Vet to add
     */
    public void add(Vet vet) {
        EntityManager em = DatabaseUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        
        try {
            tx.begin();
            em.persist(vet);
            tx.commit();
            System.out.println("Vet added successfully: " + vet.getName());
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Error adding vet: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    /**
     * Update an existing vet
     * @param vet Vet to update
     */
    public void update(Vet vet) {
        EntityManager em = DatabaseUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        
        try {
            tx.begin();
            em.merge(vet);
            tx.commit();
            System.out.println("Vet updated successfully: " + vet.getName());
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Error updating vet: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    /**
     * Delete a vet from the database
     * @param vetID ID of vet to delete
     */
    public void delete(int vetID) {
        EntityManager em = DatabaseUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        
        try {
            tx.begin();
            Vet vet = em.find(Vet.class, vetID);
            if (vet != null) {
                em.remove(vet);
                System.out.println("Vet deleted successfully: " + vet.getName());
            } else {
                System.out.println("Vet not found with ID: " + vetID);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Error deleting vet: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    /**
     * Get a vet by ID
     * @param vetID Vet ID
     * @return Vet object or null
     */
    public Vet get(int vetID) {
        EntityManager em = DatabaseUtil.getEntityManager();
        Vet vet = null;
        
        try {
            vet = em.find(Vet.class, vetID);
        } catch (Exception e) {
            System.err.println("Error retrieving vet: " + e.getMessage());
        } finally {
            em.close();
        }
        
        return vet;
    }
    
    /**
     * Get all vets from the database
     * @return List of all vets
     */
    public List<Vet> getAll() {
        EntityManager em = DatabaseUtil.getEntityManager();
        List<Vet> vets = null;
        
        try {
            vets = em.createQuery("SELECT v FROM Vet v", Vet.class).getResultList();
        } catch (Exception e) {
            System.err.println("Error retrieving all vets: " + e.getMessage());
        } finally {
            em.close();
        }
        
        return vets;
    }
}