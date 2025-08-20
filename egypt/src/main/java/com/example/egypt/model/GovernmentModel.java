package com.example.egypt.model;

import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "government")
public class GovernmentModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private String image;

    // FIX: mappedBy should match the field name "government" in TourismAttractionModel
    @OneToMany(mappedBy = "government", cascade = CascadeType.ALL)
    private List<TourismAttractionModel> attractions;

    public GovernmentModel() {}

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }
    public List<TourismAttractionModel> getAttractions() {
        return attractions;
    }
    public void setAttractions(List<TourismAttractionModel> attractions) {
        this.attractions = attractions;
    }

    @Override
    public String toString() {
        return "GovernmentModel [id=" + id + ", name=" + name + 
               ", description=" + description + ", image=" + image + "]";
    }
}
