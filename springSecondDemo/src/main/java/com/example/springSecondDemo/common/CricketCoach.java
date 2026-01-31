package com.example.springSecondDemo.common;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.apache.catalina.users.SparseUserDatabase;
import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach {

    public CricketCoach() {
        System.out.println(
                "Constructor of " + getClass().getSimpleName() + " is called!"
        );
    }

//    // define our init method
//    @PostConstruct
//    public void doMyStartupStuff(){
//        System.out.println("In doMyStartupStuff " + getClass().getSimpleName());
//    }
//
//    // define our destroy method
//    @PreDestroy
//    public void doMyShutdownStuff(){
//        System.out.println("In doMyShutdownStuff " + getClass().getSimpleName());
//    }

    @Override
    public String getDailyWorkout(){
        return "Practice bowling 100 times.";
    }
}
