package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Rating;
import com.examly.springapp.repository.RatingRepo;

@Service
public class RatingServiceImpl implements RatingService {
    private final RatingRepo ratingRepo;

    public RatingServiceImpl(RatingRepo ratingRepo) {
        this.ratingRepo = ratingRepo;
    }

     public Rating createRating(Rating r)
    {
        return ratingRepo.save(r);
    }

    public List<Rating>getAllRating(){
        List<Rating>rate=ratingRepo.findAll();
        if(rate.isEmpty()){
            throw new RuntimeException("No rating found");
        }else{
            return rate;
        }
        
    }

    public Rating getRatingById(Long ratingId){
        Optional<Rating>rates=ratingRepo.findById(ratingId);
        if(rates.isPresent()){
            return rates.get();
        }else{
            return null;
        }
    }
    
}
