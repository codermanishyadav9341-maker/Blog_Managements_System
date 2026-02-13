package com.example.blog_managements_system.Dto;

public class SubCategoryRequest {

    private String categoryId;    // Paremnt Connection (Kis Category me add Karna hai);
    private String name;   // Name("java)
    private String description;


    //     Default Constructor;
    public SubCategoryRequest() {
    }


    public SubCategoryRequest(String categoryId, String name, String description) {
        this.categoryId = categoryId;
        this.name = name;
        this.description = description;

    }

//         Getter and Setter;


    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getDescription(){
        return description;
    }
}