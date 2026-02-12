package com.example.blog_managements_system.Models;


// enum ka mat_lab hota hai "Fixed Options"
// Hm phle fixed kar dete hai ki status bas ye 3 hi ho sakta hai;



public enum Status {

    //1.Define Constants (Computer ke liya) --> (User ke liya display name)
    PUBLISHED("Published"),// jab blog live hojaya;
    INREVIEW("InReview"),// jab admin check kar raha hai
    REJECTED("Rejected"); //  jab blog reject ho jaye;


    private final String displayName;   // Field to Store the display name;

    // 3. Constructor;
    // Ye tab call hota hai jab hm upar wale constants (PUBLISHED use karte hai;

    private Status(String displayName){
        this.displayName = displayName;
    }


    //4.UI pe dikhne ke liya hm ye method call karte hai;

    public String getDisplayName(){
        return displayName;
    }
}
