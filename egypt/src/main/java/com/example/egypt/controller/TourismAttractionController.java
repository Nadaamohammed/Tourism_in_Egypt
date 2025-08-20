package com.example.egypt.controller;

import com.example.egypt.model.TourismAttractionModel;
import com.example.egypt.service.TourismAttractionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tourism")
public class TourismAttractionController {

    @Autowired
    private TourismAttractionService tourismAttractionService;

    @GetMapping("/all")
    public String getAllAttractions() {
        return tourismAttractionService.getAllAttractions();}

    @GetMapping("/get/{id}")
    public String getAttractionById(Long id) {
        return tourismAttractionService.getAttractionById(id); }
    
    @PostMapping("/create")
    public String createAttraction(TourismAttractionModel attraction) {
        return tourismAttractionService.createAttraction(attraction);}


    @PostMapping("/update/{id}")
    public String updateAttraction(Long id, TourismAttractionModel attractionDetails) {
        return tourismAttractionService.updateAttraction(id, attractionDetails);}
    
    @PostMapping("/delete/{id}")
    public void deleteAttraction(Long id) {
        tourismAttractionService.deleteAttraction(id);}
        


}
