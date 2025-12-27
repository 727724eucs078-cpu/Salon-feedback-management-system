package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    @GetMapping("/{id}")
    public String getRatingById(@PathVariable int id) {
        return "Rating " + id;
    }
}
