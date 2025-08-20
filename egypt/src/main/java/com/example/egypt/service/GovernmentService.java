package com.example.egypt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.egypt.model.GovernmentModel;
import com.example.egypt.model.TourismAttractionModel;
import com.example.egypt.repository.GovernmentRepository;

@Service
public class GovernmentService {

    @Autowired
    private GovernmentRepository governmentRepository;

    // public GovernmentService(GovernmentRepository governmentRepository) {
    //     this.governmentRepository = governmentRepository;
    // }

    public List<TourismAttractionModel> getAttractionsByGovernment(String name) {
        GovernmentModel gov = governmentRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("Government not found"));
        return gov.getAttractions();
    }

    public List<GovernmentModel> getAllGovernments() {
        return governmentRepository.findAll();
    }
    public GovernmentModel getGovernmentById(Long id) {
        return governmentRepository.findById(id).orElse(null);
    }

  public GovernmentModel createGovernment(GovernmentModel government) {
    if (government.getId() != null && governmentRepository.existsById(government.getId())) {
        throw new IllegalArgumentException("Government with this ID already exists.");
    }

    // Save the incoming government object directly
    return governmentRepository.save(government);
}

    
    public GovernmentModel updateGovernment(Long id, GovernmentModel governmentDetails) {
        GovernmentModel govern = new GovernmentModel();
        govern.setId(id);
        govern.setName(governmentDetails.getName());
        govern.setDescription(governmentDetails.getDescription());
        govern.setImage(governmentDetails.getImage());
        govern.setAttractions(governmentDetails.getAttractions());
        return governmentRepository.save(govern);

    
    }

}
