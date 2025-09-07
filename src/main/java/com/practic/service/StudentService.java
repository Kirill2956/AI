package com.practic.service;

import com.practic.entity.Student;
import com.practic.entity.StudentFeatures;
import com.practic.entity.Prediction;
import com.practic.repository.StudentRepository;
import com.practic.repository.PredictionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.scheduling.annotation.Scheduled;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

@Service
@Transactional
public class StudentService {

    private static final Logger log = LoggerFactory.getLogger(StudentService.class);
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private PredictionRepository predictionRepository;
    
    @Autowired
    private CatBoostService catBoostService;
    
    public Student createStudent(String studentId, StudentFeatures features) {
        if (studentRepository.existsByStudentId(studentId)) {
            throw new IllegalArgumentException("Student with ID " + studentId + " already exists");
        }
        
        Student student = new Student(studentId, features);
        return studentRepository.save(student);
    }
    
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }
    
    public Optional<Student> getStudentByStudentId(String studentId) {
        return studentRepository.findByStudentId(studentId);
    }
    
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    public Prediction makePrediction(Student student) {
        CatBoostService.PredictionResult result = catBoostService.predict(student.getFeatures());
        
        Prediction prediction = new Prediction(student, result.isPassed(), result.getProbability());
        return predictionRepository.save(prediction);
    }
    
    public List<Prediction> getStudentPredictions(Student student) {
        return predictionRepository.findByStudentOrderByPredictedAtDesc(student);
    }
    
    public List<Prediction> getPredictionsByResult(Boolean passed) {
        return predictionRepository.findByPassed(passed);
    }
    
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

}
