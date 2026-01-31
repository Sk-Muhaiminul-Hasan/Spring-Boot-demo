package com.example.springSecondDemo.rest;

import com.example.springSecondDemo.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    private Coach myCoach;

//    Constructor Injection
    @Autowired
    public DemoController(@Qualifier("aquatic") Coach theCoach){
        System.out.println(
                "Constructor of " + getClass().getSimpleName() + " is called!"
        );
        myCoach = theCoach;

    }

    //Setter Injection
//    @Autowired
//    public void setCoach(Coach theCoach){
//        myCoach = theCoach;
//    }
    @GetMapping("/dailyworkout")
    public String getDailyWorkout(){
        return myCoach.getDailyWorkout();
    }



}
