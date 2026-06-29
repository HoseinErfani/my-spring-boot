package com.example.demo5.rest;

import com.example.demo5.common.CricketCoach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    private CricketCoach myCouch;

    @Autowired
    public DemoController(@Qualifier("cricketCoach") CricketCoach myCouch) {
        this.myCouch = myCouch;
    }

    @GetMapping("/dailyworkout")
    public String dailyworkout() {
        return myCouch.getDailyWorkout();
    }

}
