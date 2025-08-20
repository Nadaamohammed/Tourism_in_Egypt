package com.example.egypt.repository;

//import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.egypt.model.GovernmentModel;
import com.example.egypt.model.TourismAttractionModel;

public interface TourismAttractionRepository extends JpaRepository<TourismAttractionModel, Long> {
    Optional<TourismAttractionModel> findByGovernment(GovernmentModel government);
}