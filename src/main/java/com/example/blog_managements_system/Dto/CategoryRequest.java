package com.example.blog_managements_system.Dto;



// DTO(Date Transfer Object) - Ye wo parchhi hai jo user bharke dega
// Isme sirf wo data hota hai jo user se sever tak aana chaiya;

public class CategoryRequest {

    private String title;  // Category ka namm-("Tech);
    private String desc; // descriptions;
    private String cUrl;  // Image Url


//    Default constructor  (FrameWork ko kabhi kabhi khali constructor chaiya hota hai);
    public CategoryRequest(){}

    public CategoryRequest(String title ,String desc,String cUrl){
        this.title = title;
        this.desc = desc;
        this.cUrl = cUrl;
    }

//    Getter and Setter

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
