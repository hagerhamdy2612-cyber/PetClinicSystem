package com.clinic.queries;

import com.clinic.entity.Pet;
import com.clinic.entity.Vet;
import com.clinic.util.DatabaseUtil;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

/**
 * Clinic Queries - JPQL Queries for the Pet Clinic System
 */
public class ClinicQueries {
    
    /**
     * Get all pets for a specific owner
     * @param ownerID Owner's ID
     * @return List of pets belonging to the owner
     */
    public List<Pet> getPetsByOwner(int ownerID) {
        EntityManager em = DatabaseUtil.getEntityManager();
        List<Pet> pets = null;
        
        try {
            String jpql = "SELECT p FROM Pet p WHERE p.owner.ownerID = :ownerID";
            TypedQuery<Pet> query = em.createQuery(jpql, Pet.class);
            query.setParameter("ownerID", ownerID);
            pets = query.getResultList();
            
            System.out.println("\n=== Pets for Owner ID " + ownerID + " ===");
            if (pets.isEmpty()) {
                System.out.println("No pets found for this owner.");
            } else {
                for (Pet pet : pets) {
                    System.out.println("- " + pet.getName() + " (" + pet.getSpecies() + ")");
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting pets by owner: " + e.getMessage());
        } finally {
            em.close();
        }
        
        return pets;
    }
    
    /**
     * Get all pets handled by a specific vet
     * @param vetID Vet's ID
     * @return List of pets assigned to the vet
     */
    public List<Pet> getPetsByVet(int vetID) {
        EntityManager em = DatabaseUtil.getEntityManager();
        List<Pet> pets = null;
        
        try {
            String jpql = "SELECT p FROM Pet p WHERE p.vet.vetID = :vetID";
            TypedQuery<Pet> query = em.createQuery(jpql, Pet.class);
            query.setParameter("vetID", vetID);
            pets = query.getResultList();
            
            System.out.println("\n=== Pets handled by Vet ID " + vetID + " ===");
            if (pets.isEmpty()) {
                System.out.println("No pets assigned to this vet.");
            } else {
                for (Pet pet : pets) {
                    System.out.println("- " + pet.getName() + " (" + pet.getSpecies() + ", " + pet.getBreed() + ")");
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting pets by vet: " + e.getMessage());
        } finally {
            em.close();
        }
        
        return pets;
    }
    
    /**
     * Count pets by species
     * @param species Species name (e.g., "Dog", "Cat")
     * @return Number of pets of that species
     */
    public long countPetsBySpecies(String species) {
        EntityManager em = DatabaseUtil.getEntityManager();
        long count = 0;
        
        try {
            String jpql = "SELECT COUNT(p) FROM Pet p WHERE p.species = :species";
            TypedQuery<Long> query = em.createQuery(jpql, Long.class);
            query.setParameter("species", species);
            count = query.getSingleResult();
            
            System.out.println("\n=== Pet Count for Species: " + species + " ===");
            System.out.println("Total: " + count + " pet(s)");
        } catch (Exception e) {
            System.err.println("Error counting pets by species: " + e.getMessage());
        } finally {
            em.close();
        }
        
        return count;
    }
    
    /**
     * List vets by specialization
     * @param specialization Vet specialization (e.g., "Surgery", "Cardiology")
     * @return List of vets with that specialization
     */
    public List<Vet> getVetsBySpecialization(String specialization) {
        EntityManager em = DatabaseUtil.getEntityManager();
        List<Vet> vets = null;
        
        try {
            String jpql = "SELECT v FROM Vet v WHERE v.specialization = :specialization";
            TypedQuery<Vet> query = em.createQuery(jpql, Vet.class);
            query.setParameter("specialization", specialization);
            vets = query.getResultList();
            
            System.out.println("\n=== Vets with Specialization: " + specialization + " ===");
            if (vets.isEmpty()) {
                System.out.println("No vets found with this specialization.");
            } else {
                for (Vet vet : vets) {
                    System.out.println("- Dr. " + vet.getName() + " (ID: " + vet.getVetID() + ")");
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting vets by specialization: " + e.getMessage());
        } finally {
            em.close();
        }
        
        return vets;
    }
    
    /**
     * Get all species with their counts
     */
    public void getSpeciesStatistics() {
        EntityManager em = DatabaseUtil.getEntityManager();
        
        try {
            String jpql = "SELECT p.species, COUNT(p) FROM Pet p GROUP BY p.species";
            List<Object[]> results = em.createQuery(jpql).getResultList();
            
            System.out.println("\n=== Species Statistics ===");
            if (results.isEmpty()) {
                System.out.println("No pets in the database.");
            } else {
                for (Object[] result : results) {
                    String species = (String) result[0];
                    Long count = (Long) result[1];
                    System.out.println(species + ": " + count + " pet(s)");
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting species statistics: " + e.getMessage());
        } finally {
            em.close();
        }
    }
}