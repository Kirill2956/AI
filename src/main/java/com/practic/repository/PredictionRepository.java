package com.practic.repository;

import com.practic.entity.Prediction;
import com.practic.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PredictionRepository extends JpaRepository<Prediction, Long> {
    
    List<Prediction> findByStudent(Student student);
    
    List<Prediction> findByStudentOrderByPredictedAtDesc(Student student);
    
    List<Prediction> findByPassed(Boolean passed);
    
    void deleteByStudent(Student student);
}
