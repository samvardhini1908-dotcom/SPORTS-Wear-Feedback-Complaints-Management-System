package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Rating;

public interface RatingService {

    Rating createRating(Rating r);
    List<Rating>getAllRating();
    Rating getRatingById(Long ratingId);
}