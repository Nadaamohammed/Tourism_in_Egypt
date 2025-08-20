package com.example.egypt.model;

import java.sql.Date;
import jakarta.persistence.*;

@Entity
@Table(name = "attraction")
public class TourismAttractionModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private String image;
    private Date historicalPeriod;
    private String location;

    @ManyToOne
    @JoinColumn(name = "government_id", nullable = false)
    private GovernmentModel government;

    public TourismAttractionModel() {}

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
    public Date getHistoricalPeriod() {
        return historicalPeriod;
    }
    public void setHistoricalPeriod(Date historicalPeriod) {
        this.historicalPeriod = historicalPeriod;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public GovernmentModel getGovernment() {
        return government;
    }
    public void setGovernment(GovernmentModel government) {
        this.government = government;
    }

    @Override
    public String toString() {
        return "TourismAttractionModel [id=" + id + ", name=" + name + 
               ", description=" + description + ", image=" + image + "]";
    }
}
