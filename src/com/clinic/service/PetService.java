package com.clinic.service;

import com.clinic.entity.Pet;
import com.clinic.util.DatabaseUtil;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

/**
 * Pet Service - CRUD operations for Pet entity
 */
public class PetService {
    
    /**
     * Add a new pet to the database
     * @param pet Pet to add
     */
    public void add(Pet pet) {
        EntityManager em = DatabaseUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        
        try {
            tx.begin();
            em.persist(pet);
            tx.commit();
            System.out.println("Pet added successfully: " + pet.getName());
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Error adding pet: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    /**
     * Update an existing pet
     * @param pet Pet to update
     */
    public void update(Pet pet) {
        EntityManager em = DatabaseUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        
        try {
            tx.begin();
            em.merge(pet);
            tx.commit();
            System.out.println("Pet updated successfully: " + pet.getName());
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Error updating pet: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    /**
     * Delete a pet from the database
     * @param petID ID of pet to delete
     */
    public void delete(int petID) {
        EntityManager em = DatabaseUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        
        try {
            tx.begin();
            Pet pet = em.find(Pet.class, petID);
            if (pet != null) {
                em.remove(pet);
                System.out.println("Pet deleted successfully: " + pet.getName());
            } else {
                System.out.println("Pet not found with ID: " + petID);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            System.err.println("Error deleting pet: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    
    /**
     * Get a pet by ID
     * @param petID Pet ID
     * @return Pet object or null
     */
    public Pet get(int petID) {
        EntityManager em = DatabaseUtil.getEntityManager();
        Pet pet = null;
        
        try {
            pet = em.find(Pet.class, petID);
        } catch (Exception e) {
            System.err.println("Error retrieving pet: " + e.getMessage());
        } finally {
            em.close();
        }
        
        return pet;
    }
    
    /**
     * Get all pets from the database
     * @return List of all pets
     */
    public List<Pet> getAll() {
        EntityManager em = DatabaseUtil.getEntityManager();
        List<Pet> pets = null;
        
        try {
            pets = em.createQuery("SELECT p FROM Pet p", Pet.class).getResultList();
        } catch (Exception e) {
            System.err.println("Error retrieving all pets: " + e.getMessage());
        } finally {
            em.close();
        }
        
        return pets;
    }
}