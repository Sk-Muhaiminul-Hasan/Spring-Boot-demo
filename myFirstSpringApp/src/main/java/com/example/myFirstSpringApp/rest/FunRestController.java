package com.example.myFirstSpringApp.rest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {

    //Expose "/" that return "Hello World"

    @GetMapping("/")
    public String hello() {
        return "Hello World!";
    }

    //Exposing a new endpoint while using dev tools
    @GetMapping("workout")
    public String getDailyWorkout() {
        return "Run a hard 5k!";
    }

    @GetMapping("/fortune")
    public String getDailyForturne() {
        return "Today is your lucky day!";
    }

    //injected properties

    @Value("${coach.name}")
    private String coachName;

    @GetMapping("/coachName")
    public String getCoachName() {
        return coachName;
    }

    @Value("${team.name}")
    private String teamName;

    @GetMapping("/teamName")
    public String getTeamName() {
        return teamName;
    }
}
