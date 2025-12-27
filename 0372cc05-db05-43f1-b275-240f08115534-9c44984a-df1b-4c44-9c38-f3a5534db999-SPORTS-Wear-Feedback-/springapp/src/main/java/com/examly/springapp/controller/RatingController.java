package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.examly.springapp.model.Rating;
import com.examly.springapp.service.RatingService;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    private final RatingService ratingService;

    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    

    @PostMapping
    public ResponseEntity<Rating> createRating(@RequestBody Rating r){
        try{
            Rating rating= ratingService.createRating(r);
            return ResponseEntity.status(200).body(rating);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    } 


    @GetMapping
    public ResponseEntity<List<Rating>>getAllRating(){
        try{
            List<Rating>rate=ratingService.getAllRating();
            return ResponseEntity.status(200).body(rate);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rating>getRatingById(@PathVariable Long ratingId){
        try{
            Rating rates=ratingService.getRatingById(ratingId);
            return ResponseEntity.status(200).body(rates);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }
    }
    
    
}
