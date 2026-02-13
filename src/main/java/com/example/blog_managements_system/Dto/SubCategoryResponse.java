package com.example.blog_managements_system.Dto;

public class SubCategoryResponse {

    private String id;
    private String categoryId;
    private String name;


    public SubCategoryResponse(){}   // default Constructor;


    public SubCategoryResponse(String id,String categoryId,String name){
        this.id = id;
        this.categoryId = categoryId;
        this.name = name;
    }


//     Using getter and Setter;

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
        this.name = name;
    }

    public String getName(){
        return name;
    }
}
