package com.example.blog_managements_system.Dto;

public class UserResponse {

    private String id;
    private String username;
    private String email;
    private String profileUrl;
    private String phoneNumber;


    public UserResponse(){}  // default Constructor;


    public UserResponse(String id,String username,String email,String profileUrl,String phoneNumber){
        this.id = id;
        this.username = username;
        this.email = email;
        this.profileUrl = profileUrl;
        this.phoneNumber = phoneNumber;

    }


//     Using Getter and Setter;

    public void setId(String id){
        this.id = id;
    }

    public String getId(){
        return id;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public String getUsername(){
        return username;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getEmail(){
        return email;
    }

    public void setProfileUrl(String profileUrl){
        this.profileUrl = profileUrl;
    }

    public String getProfileUrl(){
        return profileUrl;
    }

    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }
}
