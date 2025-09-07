package com.practic.controller;

import com.practic.dto.PredictionRequest;
import com.practic.entity.StudentFeatures;
import com.practic.dto.PredictionResponseDto;
import com.practic.service.CatBoostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class PredictionController {
    
    private final CatBoostService catBoostService;

    @Autowired
    public PredictionController(CatBoostService catBoostService) {
        this.catBoostService = catBoostService;
    }
    
    
    
    

    @PostMapping(path = "/predict", consumes = "application/json", produces = "application/json")
    public PredictionResponseDto predictSimple(@Valid @RequestBody PredictionRequest request) {
        StudentFeatures features = convertToEntity(request);
        CatBoostService.PredictionResult result = catBoostService.predict(features);
        return new PredictionResponseDto(result.getProbability());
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
    
    
}
