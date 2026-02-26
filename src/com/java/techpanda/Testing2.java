package com.java.techpanda;

public class Testing2 extends Testing {

    public static String getFullName(String firstName, String secondName){
        return firstName + " " + secondName + "-";
    }

    public static String getFullName(String firstName, String seperator, String secondName){
        return firstName + seperator + secondName + "-";
    }

    public static String getFullName(){
        return "Raja" + " " + "Vignesh" + "-";
    }
}