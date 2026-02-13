package com.example.blog_managements_system.Dto;

public class UserRequest {
    private String username;
    private String email;
    private String name;
    private String password;
    private String profileUrl;
    private String phoneNumber;


    public UserRequest(){}  // default constructor;

    public UserRequest(String username,String email,String name,String password,String profileUrl,String phoneNumber){
        this.username = username;
        this.email = email;
        this.name = name;
        this.password = password;
        this.profileUrl = profileUrl;
        this.phoneNumber = phoneNumber;

    }

//     Using Getter and Setter;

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

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public String getPassword(){
        return password;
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
