package com.example.egypt.repository;


import com.example.egypt.model.GovernmentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GovernmentRepository extends JpaRepository<GovernmentModel, Long> {
    
    Optional<GovernmentModel> findByName(String name);
}

