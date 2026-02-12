package com.example.blog_managements_system.Models;

import com.fasterxml.jackson.annotation.JsonTypeId;

import java.time.LocalDateTime;


public class Category {

    private String id;   // Unique id har category ke liye

    private String name;  //Category

    private String description;    // Category ka chota detail;

    private String imageUrl;    // Category ka Image URL;

    private boolean active;    // agar hai = True ,/ Nahi hai to = false;

    private LocalDateTime createdDTM;

    private String createdBy;

    private String status;



//    Using getter and setter

    public void setId(String id){
        this.id = id;
    }

    public String getId(){
        return id;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getDescription(){
        return description;
    }

    public void setActive(boolean active){
        this.active = active;
    }

    public boolean getActive(){
        return active;
    }

    public void setCreatedBy(String createdBy){
        this.createdBy = createdBy;
    }

    public String getCreatedBy(){
        return createdBy;
    }

    public void setStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }

    public void setImageUrl(String imageUrl){
        this.imageUrl = imageUrl;
    }

    public String getImageUrl(){
        return imageUrl;
    }

    public void setCreatedDTM(LocalDateTime createdDTM){
        this.createdDTM = createdDTM;
    }

    public LocalDateTime getCreatedDTM(){
        return createdDTM;
    }
}
