package com.example.springSecondDemo.common;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class TennisCoach implements Coach {

    public TennisCoach() {
        System.out.println(
                "Constructor of " + getClass().getSimpleName() + " is called!"
        );
    }
    @Override
    public String getDailyWorkout(){
        return "Practice your serve 100 times";
    }
}
