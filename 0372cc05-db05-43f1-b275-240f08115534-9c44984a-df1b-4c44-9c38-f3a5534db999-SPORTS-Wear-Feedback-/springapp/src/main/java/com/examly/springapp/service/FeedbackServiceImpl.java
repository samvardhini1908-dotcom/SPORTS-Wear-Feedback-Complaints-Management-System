package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Feedback;
import com.examly.springapp.repository.FeedbackRepo;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    private final FeedbackRepo feedbackRepo;

    public FeedbackServiceImpl(FeedbackRepo feedbackRepo) {
        this.feedbackRepo = feedbackRepo;
    }
    
     public Feedback createFeedback(Feedback c)
    {
        return feedbackRepo.save(c);
    }

    public List<Feedback>getAllFeedback(){
        List<Feedback>feedbacks=feedbackRepo.findAll();
        if(feedbacks.isEmpty()){
            throw new RuntimeException("No feedback found");
        }else{
            return feedbacks;
        }
        
    }

    public Feedback getFeedbackById(Long feedbackId){
        Optional<Feedback>feedbacks=feedbackRepo.findById(feedbackId);
        if(feedbacks.isPresent()){
            return feedbacks.get();
        }else{
            return null;
        }
    }




    
}
