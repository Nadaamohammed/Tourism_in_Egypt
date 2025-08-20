package com.example.egypt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.egypt.model.GovernmentModel;
import com.example.egypt.model.TourismAttractionModel;
import com.example.egypt.service.GovernmentService;

@RestController
@RequestMapping("/government")
public class GovernmentController {
    @Autowired
    private GovernmentService governmentService;

    // public GovernmentController(GovernmentService governmentService) {
    //     this.governmentService = governmentService;
    // }

    @GetMapping("/{name}/attractions")
    public List<TourismAttractionModel> getAttractionsByGovernment(@PathVariable String name) {
        return governmentService.getAttractionsByGovernment(name);
    }

    @GetMapping("/all")
    public String getAllGovernments() {
        return governmentService.getAllGovernments().toString();}
    

    @GetMapping("/get/{id}")
    public String getGovernmentById(Long id) {
        return governmentService.getGovernmentById(id).toString();
    }
    @PostMapping("/create")
    public String createGovernment(GovernmentModel government) {
        return governmentService.createGovernment(government).toString();
    }
    @PutMapping("/{id}")
    public ResponseEntity<GovernmentModel> updateGovernment(
            @PathVariable Long id,
            @RequestBody GovernmentModel governmentDetails) {
        return ResponseEntity.ok(governmentService.updateGovernment(id, governmentDetails));
    }
    

    

}
