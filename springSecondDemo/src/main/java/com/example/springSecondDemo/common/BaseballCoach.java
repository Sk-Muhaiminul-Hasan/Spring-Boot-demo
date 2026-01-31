package com.example.springSecondDemo.common;

import org.springframework.stereotype.Component;

@Component
public class BaseballCoach implements Coach {

    public BaseballCoach() {
        System.out.println(
                "Constructor of " + getClass().getSimpleName() + " is called!"
        );
    }
    @Override
    public String getDailyWorkout(){
        return "Spend 1 hour in batting practice";
    }
}
