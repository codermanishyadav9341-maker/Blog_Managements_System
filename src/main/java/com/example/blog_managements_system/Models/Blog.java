package com.example.blog_managements_system.Models;

import java.util.List;
import java.util.Date;

public class Blog {

    private String id;

    private String title;

    private String description;

    private String content;

    private String status;

    private String authorId;

    private Date createdAt;


    private List<CategoryMapping> categoryMappings;

//    Using getter and Setter methods

    public void setId(String id){
        this.id  = id;
    }

    public String getId(){
        return id;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public String getTitle(){
        return title;
    }

    public void setDescription(String description){
        this.description = description;

    }

    public String getDescription(){
        return description;
    }

    public void setContent(String content){
        this.content = content;
    }

    public String getContent(){
        return content;
    }

    public void setStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }

    public void setAuthorId(String authorId){
        this.authorId = authorId;
    }

    public String getAuthorId(){
        return authorId;
    }

    public void setCreatedAt(Date createdAt){
        this.createdAt = createdAt;
    }

    public Date getCreatedAt(){
        return createdAt;
    }

    public void setCategoryMappings(List<CategoryMapping> categoryMappings){
        this.categoryMappings = categoryMappings;
    }

    public List<CategoryMapping> getCategoryMappings(){
        return categoryMappings;
    }
}
