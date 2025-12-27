// package com.examly.springapp.repository;

// import javax.swing.text.html.parser.Entity;

// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;
// import org.yaml.snakeyaml.events.Event.ID;

// @Repository
// public interface RatingRepo extends JpaRepository<Entity,ID>{

    
// }
package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Rating;

@Repository
public interface RatingRepo extends JpaRepository<Rating,Long> {

    
}