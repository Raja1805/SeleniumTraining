package com.java.techpanda;


public class Testing {
    public static void main(String[] args) {
        System.out.print(getFullName("Raja", "Vignesh") + "\n");
        System.out.print(getFullName("Raja", " " , "Vignesh") + "\n");
        System.out.print(getFullName() + "\n");


        Testing2 testing2 = new Testing2();
        System.out.print(testing2.getFullName("Raja", "Vignesh"));

    }

    public static String getFullName(String firstName, String secondName){
        return firstName + " " + secondName;
    }

    public static String getFullName(String firstName, String seperator, String secondName){
        return firstName + seperator + secondName;
    }

    public static String getFullName(){
        return "Raja" + " " + "Vignesh";
    }
}