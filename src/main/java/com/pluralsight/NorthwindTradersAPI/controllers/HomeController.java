package com.pluralsight.NorthwindTradersAPI.controllers;

import org.springframework.web.bind.annotation.*;


@RestController
public class HomeController {

    @RequestMapping(path = "/greetings", method = RequestMethod.GET)
    public String index (@RequestParam(defaultValue = "World") String country){
        return "Hello " + country + "!";
    }
}
