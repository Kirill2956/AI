package com.practic.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "predictions")
public class Prediction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    
    @Column(nullable = false)
    private Boolean passed;
    
    @Column(nullable = false)
    private Double probability;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ConfidenceLevel confidenceLevel;
    
    @Column(nullable = false)
    private LocalDateTime predictedAt;
    
    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    public enum ConfidenceLevel {
        HIGH, MEDIUM, LOW
    }
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (predictedAt == null) {
            predictedAt = LocalDateTime.now();
        }
    }
    

    public Prediction() {}
    
    public Prediction(Student student, Boolean passed, Double probability) {
        this.student = student;
        this.passed = passed;
        this.probability = probability;
        this.confidenceLevel = calculateConfidenceLevel(probability);
    }
    
    private ConfidenceLevel calculateConfidenceLevel(Double probability) {
        if (probability >= 0.8) {
            return ConfidenceLevel.HIGH;
        } else if (probability >= 0.6) {
            return ConfidenceLevel.MEDIUM;
        } else {
            return ConfidenceLevel.LOW;
        }
    }
    

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    
    public Boolean getPassed() { return passed; }
    public void setPassed(Boolean passed) { this.passed = passed; }
    
    public Double getProbability() { return probability; }
    public void setProbability(Double probability) { 
        this.probability = probability; 
        this.confidenceLevel = calculateConfidenceLevel(probability);
    }
    
    public ConfidenceLevel getConfidenceLevel() { return confidenceLevel; }
    public void setConfidenceLevel(ConfidenceLevel confidenceLevel) { this.confidenceLevel = confidenceLevel; }
    
    public LocalDateTime getPredictedAt() { return predictedAt; }
    public void setPredictedAt(LocalDateTime predictedAt) { this.predictedAt = predictedAt; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
