package com.example.springSecondDemo.common;

public class swimCoach implements Coach{

    public swimCoach(){
        System.out.println("the constructor of " + getClass().getSimpleName() + " is called!");
    }

    @Override
    public String getDailyWorkout() {
        return "Swim 1000 meters as a warm up";
    }
}
