package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;

@Entity

public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long feedbackId;

    @Column
    private int rating;

    
    private String comment;

    // @ManyToOne
    // @JoinColumn(name = userId)
    // private Rating userId;

    // @ManyToOne
    // @JoinColumn(name = productId)
    // private Rating productId;

    public Feedback() {
    }

    public Feedback(long feedbackId,int rating, String comment)//, Rating userId, Rating productId) 
    {
        this.feedbackId=feedbackId;
        this.rating = rating;
        this.comment = comment;
        // this.userId = userId;
        // this.productId = productId;
    }

    public long getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(long feedbackId) {
        this.feedbackId = feedbackId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    // public Rating getUserId() {
    //     return userId;
    // }

    // public void setUserId(Rating userId) {
    //     this.userId = userId;
    // }

    // public Rating getProductId() {
    //     return productId;
    // }

    // public void setProductId(Rating productId) {
    //     this.productId = productId;
    // }

    
    


    
}
