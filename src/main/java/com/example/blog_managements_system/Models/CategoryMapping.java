package com.example.blog_managements_system.Models;

import java.util.List;


public class CategoryMapping {

    //1.Ye class ex bridge (Pull) ka kam kar ti hai
    //ye Blog ko bat_ati hai kii Main is Category ka hu or is_ke an_dar in sub Category ka hu;
    private String categoryId;


    //2.Uss Category ke andar ke topic hai ("java", "SpringBoot")
    //Yak Category me multiple sub_category select ho sakti hai isilya List<String> ka use kiya hai;
    private List<String> subCategoryId;


//     Using Getter and Setter;


    public void setCategoryId(String categoryId){
        this.categoryId = categoryId;
    }

    public String getCategoryId(){
        return categoryId;
    }

    public void setSubCategoryId(List<String> subCategoryId){
        this.subCategoryId = subCategoryId;
    }

    public List<String> getSubCategoryId(){
        return subCategoryId;
    }
}
