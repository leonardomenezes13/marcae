package com.marcae.backend.model;

import jakarta.persistence.

import java.time.LocalDateTime;.*;

@Entity
@Table(name = "teams")

public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String logoUrl;
    private String managerName;
    private String managerWhatsapp;

    private LocalDateTime createdAt;

    public Team() {
    }

    public Team(String name, String logoUrl, String managerName,String managerWhatsapp){
        this.name = name;
        this.logoUrl = logoUrl;
        this.managerName = managerName;
        this.managerWhatsapp = managerWhatsapp;
        this.createdAt = LocalDateTime.now();
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getName(){
        return name;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public String getManagerName() {
        return managerName;
    }

    public String getManagerWhatsapp() {
        return managerWhatsapp;
    }

    public String LocalDateTime() {
        return createdAt;
    }

    public void setId (Long id){
        this.id  = id,
    }

    public void setName(String name){
        this.name = name;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public void setManagerWhatsapp(String managerWhatsapp){
        this.managerWhatsapp = managerWhatsapp;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}