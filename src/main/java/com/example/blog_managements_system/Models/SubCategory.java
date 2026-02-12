package com.example.blog_managements_system.Models;

import java.lang.annotation.Documented;
import java.time.LocalDateTime;






public class SubCategory {

    private String id;   //1. Apni unique Pehchan (Unique Id);


    // 2. Connection Line
    //Ye batata hai ki ye sub category kis parent category se juri hai;
    private String categoryId;



    private String name;  // 3.Name (ex "java"  "Spring Boot")




    private String description;  //4. chhota sa details;



    private boolean active;

    private String status;

    private String createdBy;    // kisne banaya hai
    private LocalDateTime createdDTM;    /////////// kab banaya hai



    public void setId(String id){
        this.id = id;
    }

    public String getId(){
        return id;
    }

    public void setCategoryId(String categoryId){
        this.categoryId = categoryId;
    }

    public String getCategoryId(){
        return categoryId;
    }

    public void setName(String name){
        this.name =  name;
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

    public void setStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }

    public void setCreatedBy(String createdBy){
        this.createdBy = createdBy;
    }

    public String getCreatedBy(){
        return createdBy;
    }

    public void setActive(){
        this.active = active;
    }

    public boolean getActive(){
        return active;
    }

    public void setCreatedDTM(LocalDateTime createdDTM){
        this.createdDTM = createdDTM;
    }

    public LocalDateTime getCreatedDTM(){
        return createdDTM;
    }
}
