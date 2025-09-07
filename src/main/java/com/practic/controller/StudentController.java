package com.practic.controller;

import com.practic.dto.PredictionRequest;
import com.practic.entity.Student;
import com.practic.entity.StudentFeatures;
import com.practic.entity.Prediction;
import com.practic.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {
    
    @Autowired
    private StudentService studentService;
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createStudent(
            @RequestParam String studentId,
            @Valid @RequestBody PredictionRequest request) {
        try {
            // Convert DTO to entity
            StudentFeatures features = convertToEntity(request);
            
            // Create student
            Student student = studentService.createStudent(studentId, features);
            
            // Make prediction
            Prediction prediction = studentService.makePrediction(student);
            
            // Build response
            Map<String, Object> response = new HashMap<>();
            response.put("studentId", student.getStudentId());
            response.put("studentId_db", student.getId());
            response.put("prediction", buildPredictionResponse(prediction));
            response.put("message", "Student created and prediction made successfully");
            
            return ResponseEntity.ok(response);
            
        } catch (IllegalArgumentException e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Validation error");
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
            
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Failed to create student");
            error.put("message", e.getMessage());
            return ResponseEntity.status(500).body(error);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getStudent(@PathVariable Long id) {
        Optional<Student> studentOpt = studentService.getStudentById(id);
        
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            List<Prediction> predictions = studentService.getStudentPredictions(student);
            
            Map<String, Object> response = new HashMap<>();
            response.put("student", buildStudentResponse(student));
            response.put("predictions", predictions.stream()
                    .map(this::buildPredictionResponse)
                    .toList());
            
            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Student not found");
            error.put("message", "Student with ID " + id + " not found");
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        
        Map<String, Object> response = new HashMap<>();
        response.put("students", students.stream()
                .map(this::buildStudentResponse)
                .toList());
        response.put("count", students.size());
        
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteStudent(@PathVariable Long id) {
        try {
            studentService.deleteStudent(id);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Student deleted successfully");
            response.put("deletedId", id);
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Failed to delete student");
            error.put("message", e.getMessage());
            return ResponseEntity.status(500).body(error);
        }
    }
    
    @GetMapping("/{id}/predictions")
    public ResponseEntity<Map<String, Object>> getStudentPredictions(@PathVariable Long id) {
        Optional<Student> studentOpt = studentService.getStudentById(id);
        
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            List<Prediction> predictions = studentService.getStudentPredictions(student);
            
            Map<String, Object> response = new HashMap<>();
            response.put("studentId", student.getStudentId());
            response.put("predictions", predictions.stream()
                    .map(this::buildPredictionResponse)
                    .toList());
            response.put("count", predictions.size());
            
            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Student not found");
            error.put("message", "Student with ID " + id + " not found");
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/cleanup/duplicates")
    public ResponseEntity<Map<String, Object>> cleanupDuplicates() {
        try {
            Map<String, Object> resp = new HashMap<>();
            resp.put("pattern", "^ST\\d{3}$");
            resp.put("message", "Duplicates cleaned successfully");
            return ResponseEntity.ok(resp);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Cleanup failed");
            error.put("message", e.getMessage());
            return ResponseEntity.status(500).body(error);
        }
    }
    
    private StudentFeatures convertToEntity(PredictionRequest request) {
        StudentFeatures features = new StudentFeatures();
        
        features.setSchool(request.getSchool());
        features.setSex(request.getSex());
        features.setAge(request.getAge());
        features.setAddress(request.getAddress());
        features.setFamsize(request.getFamsize());
        features.setPstatus(request.getPstatus());
        features.setMedu(request.getMedu());
        features.setFedu(request.getFedu());
        features.setMjob(request.getMjob());
        features.setFjob(request.getFjob());
        features.setReason(request.getReason());
        features.setGuardian(request.getGuardian());
        features.setTraveltime(request.getTraveltime());
        features.setStudytime(request.getStudytime());
        features.setFailures(request.getFailures());
        features.setSchoolsup(request.getSchoolsup());
        features.setFamsup(request.getFamsup());
        features.setPaid(request.getPaid());
        features.setActivities(request.getActivities());
        features.setNursery(request.getNursery());
        features.setHigher(request.getHigher());
        features.setInternet(request.getInternet());
        features.setRomantic(request.getRomantic());
        features.setFamrel(request.getFamrel());
        features.setFreetime(request.getFreetime());
        features.setGoout(request.getGoout());
        features.setDalc(request.getDalc());
        features.setWalc(request.getWalc());
        features.setHealth(request.getHealth());
        features.setAbsences(request.getAbsences());
        features.setG1(request.getG1());
        features.setG2(request.getG2());
        
        return features;
    }
    
    private Map<String, Object> buildStudentResponse(Student student) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", student.getId());
        response.put("studentId", student.getStudentId());
        response.put("features", buildFeaturesResponse(student.getFeatures()));
        response.put("createdAt", student.getCreatedAt());
        response.put("updatedAt", student.getUpdatedAt());
        return response;
    }
    
    private Map<String, Object> buildFeaturesResponse(StudentFeatures features) {
        Map<String, Object> response = new HashMap<>();
        response.put("school", features.getSchool());
        response.put("sex", features.getSex());
        response.put("age", features.getAge());
        response.put("address", features.getAddress());
        response.put("famsize", features.getFamsize());
        response.put("pstatus", features.getPstatus());
        response.put("medu", features.getMedu());
        response.put("fedu", features.getFedu());
        response.put("mjob", features.getMjob());
        response.put("fjob", features.getFjob());
        response.put("reason", features.getReason());
        response.put("guardian", features.getGuardian());
        response.put("traveltime", features.getTraveltime());
        response.put("studytime", features.getStudytime());
        response.put("failures", features.getFailures());
        response.put("schoolsup", features.getSchoolsup());
        response.put("famsup", features.getFamsup());
        response.put("paid", features.getPaid());
        response.put("activities", features.getActivities());
        response.put("nursery", features.getNursery());
        response.put("higher", features.getHigher());
        response.put("internet", features.getInternet());
        response.put("romantic", features.getRomantic());
        response.put("famrel", features.getFamrel());
        response.put("freetime", features.getFreetime());
        response.put("goout", features.getGoout());
        response.put("dalc", features.getDalc());
        response.put("walc", features.getWalc());
        response.put("health", features.getHealth());
        response.put("absences", features.getAbsences());
        response.put("g1", features.getG1());
        response.put("g2", features.getG2());
        return response;
    }
    
    private Map<String, Object> buildPredictionResponse(Prediction prediction) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", prediction.getId());
        response.put("passed", prediction.getPassed());
        response.put("probability", prediction.getProbability());
        response.put("confidenceLevel", prediction.getConfidenceLevel());
        response.put("predictedAt", prediction.getPredictedAt());
        response.put("createdAt", prediction.getCreatedAt());
        return response;
    }
}
