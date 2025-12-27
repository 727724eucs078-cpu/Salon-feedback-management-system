package com.examly.springapp.service;

import com.examly.springapp.model.Rating;
import com.examly.springapp.repository.RatingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingServiceImpl implements RatingService {

    @Autowired
    private RatingRepo ratingRepo;

    @Override
    public Rating addRating(Rating rating) {
        return ratingRepo.save(rating);
    }

    @Override
    public List<Rating> getAllRatings() {
        return ratingRepo.findAll();
    }

    @Override
    public Rating getRatingById(Long id) {
        return ratingRepo.findById(id).orElse(null);
    }

    @Override
    public Rating updateRating(Long id, Rating rating) {
        Rating existing = ratingRepo.findById(id).orElse(null);
        if (existing != null) {
            existing.setRating(rating.getRating());
            return ratingRepo.save(existing);
        }
        return null;
    }

    @Override
    public void deleteRating(Long id) {
        ratingRepo.deleteById(id);
    }
}