package com.example.egypt.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.egypt.model.TourismAttractionModel;

import com.example.egypt.repository.TourismAttractionRepository;

@Service
public class TourismAttractionService {

    @Autowired
    private TourismAttractionRepository tourismAttractionRepository;

    public String getAllAttractions() {
        return tourismAttractionRepository.findAll().toString();
    }
    public String getAttractionById(Long id) {
        return tourismAttractionRepository.findById(id).orElse(null).toString();
    }
    public String createAttraction(TourismAttractionModel attraction) {
        if (attraction.getId() != null && tourismAttractionRepository.existsById(attraction.getId())) {
            throw new IllegalArgumentException("Attraction with this ID already exists.");
        } else {
            TourismAttractionModel newAttraction = new TourismAttractionModel();
            newAttraction.setId(attraction.getId());
            newAttraction.setName(attraction.getName());
            newAttraction.setDescription(attraction.getDescription());
            newAttraction.setImage(attraction.getImage());
            newAttraction.setGovernment(attraction.getGovernment());
            return tourismAttractionRepository.save(newAttraction).toString();
        }
    }
    public String updateAttraction(Long id, TourismAttractionModel attractionDetails) {
        TourismAttractionModel existingAttraction = tourismAttractionRepository.findById(id).orElse(null);
        if (existingAttraction != null) {
            existingAttraction.setName(attractionDetails.getName());
            existingAttraction.setDescription(attractionDetails.getDescription());
            existingAttraction.setImage(attractionDetails.getImage());
            existingAttraction.setGovernment(attractionDetails.getGovernment());
            return tourismAttractionRepository.save(existingAttraction).toString();
        } else {
            throw new IllegalArgumentException("Attraction with this ID does not exist.");
        }
    }
    public void deleteAttraction(Long id) {
        if (tourismAttractionRepository.existsById(id)) {
            tourismAttractionRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException("Attraction with this ID does not exist.");
        }
    }




}
