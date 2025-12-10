package com.clinic.main;

import com.clinic.entity.Owner;
import com.clinic.entity.Pet;
import com.clinic.entity.Vet;
import com.clinic.queries.ClinicQueries;
import com.clinic.service.OwnerService;
import com.clinic.service.PetService;
import com.clinic.service.VetService;
import com.clinic.util.DatabaseUtil;

import java.util.Date;
import java.util.List;

/**
 * Main Class - Demonstrates the Pet Clinic System
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   PET CLINIC MANAGEMENT SYSTEM (OOP)  ║");
        System.out.println("║   Using ObjectDB & JPA                ║");
        System.out.println("╚════════════════════════════════════════╝\n");
        
        // Initialize services
        OwnerService ownerService = new OwnerService();
        PetService petService = new PetService();
        VetService vetService = new VetService();
        ClinicQueries queries = new ClinicQueries();
        
        try {
            // ========================================
            // 1. CREATE OWNERS
            // ========================================
            System.out.println("\n>>> STEP 1: Creating Owners");
            System.out.println("─────────────────────────────");
            
            Owner owner1 = new Owner("John Smith", "555-1234", "123 Main St");
            Owner owner2 = new Owner("Sarah Johnson", "555-5678", "456 Oak Ave");
            Owner owner3 = new Owner("Michael Brown", "555-9012", "789 Elm St");
            
            ownerService.add(owner1);
            ownerService.add(owner2);
            ownerService.add(owner3);
            
            // ========================================
            // 2. CREATE VETS
            // ========================================
            System.out.println("\n>>> STEP 2: Creating Vets");
            System.out.println("─────────────────────────────");
            
            Vet vet1 = new Vet("Dr. Emily Chen", "General Practice");
            Vet vet2 = new Vet("Dr. Robert Williams", "Surgery");
            Vet vet3 = new Vet("Dr. Maria Garcia", "Cardiology");
            
            vetService.add(vet1);
            vetService.add(vet2);
            vetService.add(vet3);
            
            // ========================================
            // 3. CREATE PETS
            // ========================================
            System.out.println("\n>>> STEP 3: Creating Pets");
            System.out.println("─────────────────────────────");
            
            Pet pet1 = new Pet("Max", "Dog", "Golden Retriever", new Date());
            Pet pet2 = new Pet("Luna", "Cat", "Persian", new Date());
            Pet pet3 = new Pet("Charlie", "Dog", "Beagle", new Date());
            Pet pet4 = new Pet("Bella", "Cat", "Siamese", new Date());
            Pet pet5 = new Pet("Rocky", "Dog", "German Shepherd", new Date());
            
            petService.add(pet1);
            petService.add(pet2);
            petService.add(pet3);
            petService.add(pet4);
            petService.add(pet5);
            
            // ========================================
            // 4. ASSIGN PETS TO OWNERS
            // ========================================
            System.out.println("\n>>> STEP 4: Assigning Pets to Owners");
            System.out.println("─────────────────────────────");
            
            owner1.addPet(pet1); // John owns Max
            owner1.addPet(pet2); // John owns Luna
            owner2.addPet(pet3); // Sarah owns Charlie
            owner2.addPet(pet4); // Sarah owns Bella
            owner3.addPet(pet5); // Michael owns Rocky
            
            ownerService.update(owner1);
            ownerService.update(owner2);
            ownerService.update(owner3);
            
            System.out.println("✓ Pets assigned to owners successfully!");
            
            // ========================================
            // 5. ASSIGN VETS TO PETS
            // ========================================
            System.out.println("\n>>> STEP 5: Assigning Vets to Pets");
            System.out.println("─────────────────────────────");
            
            pet1.assignVet(vet1); // Max -> Dr. Chen
            pet2.assignVet(vet1); // Luna -> Dr. Chen
            pet3.assignVet(vet2); // Charlie -> Dr. Williams
            pet4.assignVet(vet3); // Bella -> Dr. Garcia
            pet5.assignVet(vet2); // Rocky -> Dr. Williams
            
            petService.update(pet1);
            petService.update(pet2);
            petService.update(pet3);
            petService.update(pet4);
            petService.update(pet5);
            
            System.out.println("✓ Vets assigned to pets successfully!");
            
            // ========================================
            // 6. DEMONSTRATE VET EXAMINING PET
            // ========================================
            System.out.println("\n>>> STEP 6: Vet Examination Demo");
            System.out.println("─────────────────────────────");
            
            vet1.examinePet(pet1);
            System.out.println();
            vet2.examinePet(pet3);
            
            // ========================================
            // 7. RETRIEVE AND DISPLAY DATA
            // ========================================
            System.out.println("\n\n>>> STEP 7: Retrieving All Data");
            System.out.println("─────────────────────────────");
            
            List<Owner> allOwners = ownerService.getAll();
            System.out.println("\n📋 ALL OWNERS:");
            for (Owner owner : allOwners) {
                System.out.println(owner);
            }
            
            List<Vet> allVets = vetService.getAll();
            System.out.println("\n👨‍⚕️ ALL VETS:");
            for (Vet vet : allVets) {
                System.out.println(vet);
            }
            
            List<Pet> allPets = petService.getAll();
            System.out.println("\n🐾 ALL PETS:");
            for (Pet pet : allPets) {
                System.out.println(pet);
            }
            
            // ========================================
            // 8. JPQL QUERIES
            // ========================================
            System.out.println("\n\n>>> STEP 8: Running JPQL Queries");
            System.out.println("═════════════════════════════════════");
            
            // Query 1: Get pets by owner
            queries.getPetsByOwner(owner1.getOwnerID());
            queries.getPetsByOwner(owner2.getOwnerID());
            
            // Query 2: Get pets by vet
            queries.getPetsByVet(vet1.getVetID());
            queries.getPetsByVet(vet2.getVetID());
            
            // Query 3: Count pets by species
            queries.countPetsBySpecies("Dog");
            queries.countPetsBySpecies("Cat");
            
            // Query 4: Get vets by specialization
            queries.getVetsBySpecialization("Surgery");
            queries.getVetsBySpecialization("General Practice");
            
            // Query 5: Species statistics
            queries.getSpeciesStatistics();
            
            // ========================================
            // 9. UPDATE OPERATIONS
            // ========================================
            System.out.println("\n\n>>> STEP 9: Update Operations");
            System.out.println("─────────────────────────────");
            
            owner1.setPhone("555-9999");
            ownerService.update(owner1);
            
            pet1.setBreed("Labrador Retriever");
            petService.update(pet1);
            
            vet1.setSpecialization("General Practice & Emergency");
            vetService.update(vet1);
            
            // ========================================
            // 10. DEMONSTRATE RELATIONSHIPS
            // ========================================
            System.out.println("\n\n>>> STEP 10: Demonstrating Relationships");
            System.out.println("─────────────────────────────");
            
            Owner retrievedOwner = ownerService.get(owner1.getOwnerID());
            System.out.println("\n🔍 Owner: " + retrievedOwner.getName());
            System.out.println("   Pets owned:");
            for (Pet pet : retrievedOwner.getPets()) {
                System.out.println("   - " + pet.getName() + " (assigned to " + 
                    (pet.getVet() != null ? "Dr. " + pet.getVet().getName() : "No vet") + ")");
            }
            
            Vet retrievedVet = vetService.get(vet2.getVetID());
            System.out.println("\n🔍 Vet: Dr. " + retrievedVet.getName());
            System.out.println("   Specialization: " + retrievedVet.getSpecialization());
            System.out.println("   Pets handled:");
            for (Pet pet : retrievedVet.getPets()) {
                System.out.println("   - " + pet.getName() + " (owned by " + 
                    pet.getOwner().getName() + ")");
            }
            
            // ========================================
            // 11. REMOVE PET FROM OWNER
            // ========================================
            System.out.println("\n\n>>> STEP 11: Removing Pet from Owner");
            System.out.println("─────────────────────────────");
            
            owner1.removePet(pet2);
            ownerService.update(owner1);
            System.out.println("✓ Luna removed from John's pets");
            
            // ========================================
            // FINAL SUMMARY
            // ========================================
            System.out.println("\n\n╔════════════════════════════════════════╗");
            System.out.println("║         SYSTEM SUMMARY                 ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.println("Total Owners: " + ownerService.getAll().size());
            System.out.println("Total Vets: " + vetService.getAll().size());
            System.out.println("Total Pets: " + petService.getAll().size());
            
        } catch (Exception e) {
            System.err.println("\n❌ Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close EntityManagerFactory
            DatabaseUtil.closeEntityManagerFactory();
            System.out.println("\n✓ Database connection closed.");
            System.out.println("\n═══════════════════════════════════════");
            System.out.println("   Program completed successfully!");
            System.out.println("═══════════════════════════════════════\n");
        }
    }
}