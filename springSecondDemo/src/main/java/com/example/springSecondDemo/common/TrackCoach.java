package com.example.springSecondDemo.common;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class TrackCoach implements Coach {

    public TrackCoach() {
        System.out.println(
                "Constructor of " + getClass().getSimpleName() + " is called!"
        );
    }
    @Override
    public String getDailyWorkout() {
        return "Run 10 laps";
    }
}
