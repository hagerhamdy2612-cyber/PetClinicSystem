package com.clinic.entity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * Pet Entity - Represents a pet in the clinic system
 * Relationships:
 * - Belongs to exactly 1 Owner (ManyToOne)
 * - Assigned to exactly 1 Vet (ManyToOne)
 */
@Entity
public class Pet implements Serializable {
    
    @Id
    @GeneratedValue
    private int petID;
    
    private String name;
    private String species;
    private String breed;
    
    @Temporal(TemporalType.DATE)
    private Date birthdate;
    
    // Many pets belong to one owner
    @ManyToOne
    private Owner owner;
    
    // Many pets can be assigned to one vet
    @ManyToOne
    private Vet vet;
    
    // Constructors
    public Pet() {}
    
    public Pet(String name, String species, String breed, Date birthdate) {
        this.name = name;
        this.species = species;
        this.breed = breed;
        this.birthdate = birthdate;
    }
    
    // Method from class diagram
    public void assignVet(Vet v) {
        this.vet = v;
        if (v != null && !v.getPets().contains(this)) {
            v.getPets().add(this);
        }
    }
    
    // Getters and Setters
    public int getPetID() {
        return petID;
    }
    
    public void setPetID(int petID) {
        this.petID = petID;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getSpecies() {
        return species;
    }
    
    public void setSpecies(String species) {
        this.species = species;
    }
    
    public String getBreed() {
        return breed;
    }
    
    public void setBreed(String breed) {
        this.breed = breed;
    }
    
    public Date getBirthdate() {
        return birthdate;
    }
    
    public void setBirthdate(Date birthdate) {
        this.birthdate = birthdate;
    }
    
    public Owner getOwner() {
        return owner;
    }
    
    public void setOwner(Owner owner) {
        this.owner = owner;
    }
    
    public Vet getVet() {
        return vet;
    }
    
    public void setVet(Vet vet) {
        this.vet = vet;
    }
    
    @Override
    public String toString() {
        return "Pet{" +
                "petID=" + petID +
                ", name='" + name + '\'' +
                ", species='" + species + '\'' +
                ", breed='" + breed + '\'' +
                ", birthdate=" + birthdate +
                ", owner=" + (owner != null ? owner.getName() : "None") +
                ", vet=" + (vet != null ? vet.getName() : "None") +
                '}';
    }
}