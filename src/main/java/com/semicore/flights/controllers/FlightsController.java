package com.semicore.flights.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class FlightsController {

    //http://localhost:9091/flights/api/v1/hello
    @GetMapping("/hello")
    public String hello(){
        return "Hello SC ATAS Customer! from Flights Service";
    }

    @GetMapping("/load-flights")
    public String loadFlights(){
        return "Flights loaded successfully!";
    }
}
