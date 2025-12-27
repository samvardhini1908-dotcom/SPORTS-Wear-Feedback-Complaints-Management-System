package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Feedback;
import com.examly.springapp.service.FeedbackService;

@RestController
@RequestMapping("/api/feedbacks")
public class FeedbackController {

    private final FeedbackService feedbackService;

    

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }



    @PostMapping
    public ResponseEntity<Feedback> createFeedback(@RequestBody Feedback f){
        try{
            Feedback feedback= feedbackService.createFeedback(f);
            return ResponseEntity.status(200).body(feedback);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    } 


    @GetMapping
    public ResponseEntity<List<Feedback>>getAllFeedback(){
        try{
            List<Feedback>feed=feedbackService.getAllFeedback();
            return ResponseEntity.status(200).body(feed);
        }
        catch(Exception e){
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Feedback>getFeedbackById(@PathVariable Long feedbackId){
        try{
            Feedback feed=feedbackService.getFeedbackById(feedbackId);
            return ResponseEntity.status(200).body(feed);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).build();
        }
    }
    
}
