package com.example.blog_managements_system.Dto;

import com.example.blog_managements_system.Models.CategoryMapping;
import java.util.List;

public class BlogRequest {
    private String id;
    private String title;
    private String description;
    private String content;
    private String authorId;


    private List<CategoryMapping> categoryMappings;

    public BlogRequest(String id , String title,String description,String content,String authorId){
        this.id = id;
        this.title = title;
        this.description = description;
        this.content = content;
        this.authorId = authorId;

    }

//     Using getter and setter;

    public void setId(String id){
        this.id = id;
    }

    public String getId(){
        return id;
    }

    public void seTitle(String title){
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

    public void setAuthorId(String authorId){
        this.authorId = authorId;
    }

    public String getAuthorId(){
        return authorId;
    }

    public void setCategoryMappings(List<CategoryMapping> categoryMappings){
        this.categoryMappings = categoryMappings;
    }

    public List<CategoryMapping> getCategoryMappings(){
        return categoryMappings;
    }
}
