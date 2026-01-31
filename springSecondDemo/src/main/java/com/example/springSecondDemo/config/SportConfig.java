package com.example.springSecondDemo.config;

import com.example.springSecondDemo.common.Coach;
import com.example.springSecondDemo.common.swimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {

    @Bean("aquatic") //Custom bean Id
    public Coach swimCoach(){
        return new swimCoach();
    }
}
