package com.clinic.entity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Vet Entity - Represents a veterinarian
 * Relationships:
 * - Can have 0..* Pets (OneToMany)
 */
@Entity
public class Vet implements Serializable {
    
    @Id
    @GeneratedValue
    private int vetID;
    
    private String name;
    private String specialization;
    
    // One vet can handle many pets
    @OneToMany(mappedBy = "vet")
    private List<Pet> pets;
    
    // Constructors
    public Vet() {
        this.pets = new ArrayList<>();
    }
    
    public Vet(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
        this.pets = new ArrayList<>();
    }
    
    // Method from class diagram
    public void examinePet(Pet p) {
        System.out.println("Dr. " + this.name + " is examining " + p.getName());
        System.out.println("Species: " + p.getSpecies() + ", Breed: " + p.getBreed());
        System.out.println("Examination complete!");
    }
    
    // Getters and Setters
    public int getVetID() {
        return vetID;
    }
    
    public void setVetID(int vetID) {
        this.vetID = vetID;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getSpecialization() {
        return specialization;
    }
    
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    
    public List<Pet> getPets() {
        if (pets == null) {
            pets = new ArrayList<>();
        }
        return pets;
    }
    
    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }
    
    @Override
    public String toString() {
        return "Vet{" +
                "vetID=" + vetID +
                ", name='" + name + '\'' +
                ", specialization='" + specialization + '\'' +
                ", numberOfPets=" + (pets != null ? pets.size() : 0) +
                '}';
    }
}