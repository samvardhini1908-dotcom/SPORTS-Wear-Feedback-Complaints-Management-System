package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;

@Entity
public class Rating {
    @Id
    private Long ratingId;

    @Column
    private int rate;

    // @ManyToOne
    // @JoinColumn(name = userId)
    // private Feedback userId;

    // @ManyToOne
    // @JoinColumn(name = productId)
    // private Feedback productId;

    public Rating() {
    }

    public Rating(int rate) //, Feedback userId, Feedback productId) 
    {
        this.rate = rate;
        // this.userId = userId;
        // this.productId = productId;
    }

    public Long getRatingId() {
        return ratingId;
    }

    public void setRatingId(Long ratingId) {
        this.ratingId = ratingId;
    }

    public int getRate() {
        return rate;
    }

    public void setRate(int rate) {
        this.rate = rate;
    }

    // public Feedback getUserId() {
    //     return userId;
    // }

    // public void setUserId(Feedback userId) {
    //     this.userId = userId;
    // }

    // public Feedback getProductId() {
    //     return productId;
    // }

    // public void setProductId(Feedback productId) {
    //     this.productId = productId;
    // }

    

   

    
}
