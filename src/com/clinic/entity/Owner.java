package com.clinic.entity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Owner Entity - Represents a pet owner
 * Relationships:
 * - Has 0..* Pets (OneToMany)
 */
@Entity
public class Owner implements Serializable {
    
    @Id
    @GeneratedValue
    private int ownerID;
    
    private String name;
    private String phone;
    private String address;
    
    // One owner has many pets
    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    private List<Pet> pets;
    
    // Constructors
    public Owner() {
        this.pets = new ArrayList<>();
    }
    
    public Owner(String name, String phone, String address) {
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.pets = new ArrayList<>();
    }
    
    // Methods from class diagram
    public void addPet(Pet pet) {
        if (pets == null) {
            pets = new ArrayList<>();
        }
        if (!pets.contains(pet)) {
            pets.add(pet);
            pet.setOwner(this);
        }
    }
    
    public void removePet(Pet pet) {
        if (pets == null) {
            pets = new ArrayList<>();
        }
        if (pets.contains(pet)) {
            pets.remove(pet);
            pet.setOwner(null);
        }
    }
    
    // Getters and Setters
    public int getOwnerID() {
        return ownerID;
    }
    
    public void setOwnerID(int ownerID) {
        this.ownerID = ownerID;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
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
        return "Owner{" +
                "ownerID=" + ownerID +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                ", numberOfPets=" + (pets != null ? pets.size() : 0) +
                '}';
    }
}