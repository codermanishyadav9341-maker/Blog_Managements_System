package com.example.blog_managements_system.Dto;



// Ye wo package hai jo Server se clint(UI) se pass jayega.
// Hm Model (Category) ko direct nahi bhejte ,balki is Wrapper me dal kar bhejte hai;
public class CategoryResponse {

    private String id;   // Frontend ko ID chahiye taaki wo edit/delete button bana sake;
    private String title;    //Nmae
    private String desc;    // Description
    private String cUrl;     // Image Url



    public CategoryResponse(){} // Default constructor
                    // (Zarurri hota hai jab frameWorks JSON se object banate hai



    // Parameterized Constructor;

    public CategoryResponse(String id ,String title,String desc,String cUrl){
        this.id = id;
        this.title = title;
        this.desc = desc;
        this.cUrl = cUrl;

    }


//     Getter and Setter

    public void setId(String id){
        this.id = id;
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

    public void setDesc(String desc){
        this.desc = desc;
    }

    public String getDesc(){
        return desc;
    }

    public void setCUrl(String cUrl){
        this.cUrl = cUrl;
    }

    public String getCUrl(){
        return cUrl;
    }
}
