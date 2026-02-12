package com.example.blog_managements_system.Dto;

import com.example.blog_managements_system.Models.CategoryMapping;

import java.util.List;

public class BlogResponse {
        private String id;
        private String title;
        private String description;
        private String content;
        private String authorName;
        private String status;
        private String createdTime;

        private List<CategoryMapping> categoryMappings;

        public BlogResponse(String id , String title,String description,String content,String authorName,String status,String createdTime){
            this.id = id;
            this.title  = title;
            this.description = description;
            this.content = content;
            this.authorName = authorName;
            this.status = status;
            this.createdTime = createdTime;

        }

//         Getter and Setter;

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

       public void setAuthorName(String authorName){
            this.authorName = authorName;
       }

       public String getAuthorName(){
            return authorName;
       }

       public void setStatus(String status){
            this.status = status;
       }

       public String getStatus(){
            return status;
       }

       public void setCreatedTime(String createdTime){
            this.createdTime = createdTime;
       }

       public String getCreatedTime(){
            return createdTime;
       }

       public void setCategoryMappings(List<CategoryMapping> categoryMappings){
            this.categoryMappings = categoryMappings;
       }

       public List<CategoryMapping> getCategoryMappings(){
            return categoryMappings;
       }
}
