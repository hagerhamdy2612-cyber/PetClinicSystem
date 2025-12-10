package com.clinic.service;

import com.clinic.entity.Owner;
import com.clinic.util.DatabaseUtil;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

/**
 * Owner Service - CRUD operations for Owner entity
 */
public class OwnerService {
    
    /**
     * Add a new owner to the database
     * @param owner Owner to add
     */
    public void add(Owner owner) {
        EntityManager em = DatabaseUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        
        try {
            tx.begin();
            em.persist(owner);
            tx.commit();
            System.out.println("Owner added successfully: " + owner.getName());
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Error adding owner: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    /**
     * Update an existing owner
     * @param owner Owner to update
     */
    public void update(Owner owner) {
        EntityManager em = DatabaseUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        
        try {
            tx.begin();
            em.merge(owner);
            tx.commit();
            System.out.println("Owner updated successfully: " + owner.getName());
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Error updating owner: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    /**
     * Delete an owner from the database
     * @param ownerID ID of owner to delete
     */
    public void delete(int ownerID) {
        EntityManager em = DatabaseUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        
        try {
            tx.begin();
            Owner owner = em.find(Owner.class, ownerID);
            if (owner != null) {
                em.remove(owner);
                System.out.println("Owner deleted successfully: " + owner.getName());
            } else {
                System.out.println("Owner not found with ID: " + ownerID);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Error deleting owner: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    /**
     * Get an owner by ID
     * @param ownerID Owner ID
     * @return Owner object or null
     */
    public Owner get(int ownerID) {
        EntityManager em = DatabaseUtil.getEntityManager();
        Owner owner = null;
        
        try {
            owner = em.find(Owner.class, ownerID);
        } catch (Exception e) {
            System.err.println("Error retrieving owner: " + e.getMessage());
        } finally {
            em.close();
        }
        
        return owner;
    }
    
    /**
     * Get all owners from the database
     * @return List of all owners
     */
    public List<Owner> getAll() {
        EntityManager em = DatabaseUtil.getEntityManager();
        List<Owner> owners = null;
        
        try {
            owners = em.createQuery("SELECT o FROM Owner o", Owner.class).getResultList();
        } catch (Exception e) {
            System.err.println("Error retrieving all owners: " + e.getMessage());
        } finally {
            em.close();
        }
        
        return owners;
    }
}