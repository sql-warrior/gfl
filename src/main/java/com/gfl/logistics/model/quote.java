package com.gfl.logistics.model;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Entity
public class quote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String phone;
    private String pickup;
    private String delivery;
    private String weight;
    private String equipment;
    private String details;

    private LocalDateTime createdAt = LocalDateTime.now();

    // getters & setters


    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPickup(String pickup) {
        this.pickup = pickup;
    }

    public void setDelivery(String delivery) {
        this.delivery = delivery;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public void setEquipment(String equipment) {
        this.equipment = equipment;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setId(Long id) {
        this.id = id;
    }
}