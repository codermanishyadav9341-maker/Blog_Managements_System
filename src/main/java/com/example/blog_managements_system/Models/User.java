package com.example.blog_managements_system.Models;

public class User {

    private String id;  // Unique id har user ke liya

    private String username;  // Username jis se oo id login kar sake (Unique id ho na chahiya);

    private String email; // Contact info;

    private String name;    // Real name display kar ne ke liya;

    private String profileUrl; // // Profile pictures ka Url;

    private String password;  // Security key : login karne ke liyaa

    private String phoneNumber;


//     Using getter and setter;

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

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setProfileUrl(String profileUrl){
        this.profileUrl = profileUrl;
    }

    public String getProfileUrl(){
        return profileUrl;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }
}
