package com.practic.service;

import ai.catboost.CatBoostModel;
import ai.catboost.CatBoostPredictions;
import com.practic.entity.StudentFeatures;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

@Service
public class CatBoostService {
    
    private static final Logger logger = LoggerFactory.getLogger(CatBoostService.class);
    
    private final String modelPath = "/catboost.cbm";
    
    private CatBoostModel model;
    private boolean modelLoaded = false;
    
    @PostConstruct
    public void init() {
        try {
            loadModel();
        } catch (Exception e) {
            logger.error("Failed to load CatBoost model", e);
        }
    }
    
    private void loadModel() throws IOException {
        try (InputStream is = getClass().getResourceAsStream(modelPath)) {
            if (is == null) {
                throw new IOException("Model resource not found at " + modelPath);
            }
            model = CatBoostModel.loadModel(is);
            modelLoaded = true;
            logger.info("CatBoost model loaded successfully from {}", modelPath);
        } catch (Exception e) {
            logger.error("Error loading CatBoost model", e);
            throw new IOException("Failed to load CatBoost model", e);
        }
    }
    
    public boolean isModelLoaded() {
        return modelLoaded;
    }
    
    public PredictionResult predict(StudentFeatures features) {
        if (!modelLoaded) {
            throw new IllegalStateException("CatBoost model is not loaded");
        }
        
        try {
            float[] numericFeatures = convertToNumericFeatures(features);
            String[] catFeatures = convertToCategoricalFeatures(features);
            
            CatBoostPredictions predictions = model.predict(numericFeatures, catFeatures);
            
            double probability = predictions.get(0, 0);
            
            boolean passed = probability >= 0.5;
            
            return new PredictionResult(passed, probability);
            
        } catch (Exception e) {
            logger.error("Error making prediction", e);
            throw new RuntimeException("Failed to make prediction", e);
        }
    }
    
    private float[] convertToNumericFeatures(StudentFeatures features) {
        return new float[]{
            features.getAge(),
            features.getMedu(),
            features.getFedu(),
            features.getTraveltime(),
            features.getStudytime(),
            features.getFailures(),
            features.getFamrel(),
            features.getFreetime(),
            features.getGoout(),
            features.getDalc(),
            features.getWalc(),
            features.getHealth(),
            features.getAbsences(),
            features.getG1(),
            features.getG2()
        };
    }
    
    private String[] convertToCategoricalFeatures(StudentFeatures features) {
        return new String[]{
            features.getSchool().name(),
            features.getSex().name(),
            features.getAddress().name(),
            features.getFamsize().name(),
            features.getPstatus().name(),
            features.getMjob().name(),
            features.getFjob().name(),
            features.getReason().name(),
            features.getGuardian().name(),
            features.getSchoolsup().name(),
            features.getFamsup().name(),
            features.getPaid().name(),
            features.getActivities().name(),
            features.getNursery().name(),
            features.getHigher().name(),
            features.getInternet().name(),
            features.getRomantic().name()
        };
    }
    
    private Map<String, Object> convertFeaturesToMap(StudentFeatures features) {
        Map<String, Object> featureMap = new HashMap<>();
        
        featureMap.put("school", features.getSchool().name());
        featureMap.put("sex", features.getSex().name());
        featureMap.put("address", features.getAddress().name());
        featureMap.put("family_size", features.getFamsize().name());
        featureMap.put("pstatus", features.getPstatus().name());
        featureMap.put("mjob", features.getMjob().name());
        featureMap.put("fjob", features.getFjob().name());
        featureMap.put("reason", features.getReason().name());
        featureMap.put("guardian", features.getGuardian().name());
        featureMap.put("schoolsup", features.getSchoolsup().name());
        featureMap.put("famsup", features.getFamsup().name());
        featureMap.put("paid", features.getPaid().name());
        featureMap.put("activities", features.getActivities().name());
        featureMap.put("nursery", features.getNursery().name());
        featureMap.put("higher", features.getHigher().name());
        featureMap.put("internet", features.getInternet().name());
        featureMap.put("romantic", features.getRomantic().name());
        
        featureMap.put("age", features.getAge());
        featureMap.put("medu", features.getMedu());
        featureMap.put("fedu", features.getFedu());
        featureMap.put("traveltime", features.getTraveltime());
        featureMap.put("studytime", features.getStudytime());
        featureMap.put("failures", features.getFailures());
        featureMap.put("famrel", features.getFamrel());
        featureMap.put("freetime", features.getFreetime());
        featureMap.put("goout", features.getGoout());
        featureMap.put("dalc", features.getDalc());
        featureMap.put("walc", features.getWalc());
        featureMap.put("health", features.getHealth());
        featureMap.put("absences", features.getAbsences());
        featureMap.put("g1", features.getG1());
        featureMap.put("g2", features.getG2());
        
        return featureMap;
    }
    
    public static class PredictionResult {
        private final boolean passed;
        private final double probability;
        
        public PredictionResult(boolean passed, double probability) {
            this.passed = passed;
            this.probability = probability;
        }
        
        public boolean isPassed() { return passed; }
        public double getProbability() { return probability; }
    }
}
