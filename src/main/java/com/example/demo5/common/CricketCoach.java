package com.example.demo5.common;

import org.springframework.stereotype.Component;

@Component
public class CricketCoach implements Coach{
    public CricketCoach(){
        System.out.println("in constructor"+getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout(){
        return "Crit Cricket";
    }
}
