package com.project.fitness.controller;

import com.project.fitness.dto.RecommentationRequest;
import com.project.fitness.model.Recommendation;
import com.project.fitness.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendation")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    @PostMapping("/generate")
    public ResponseEntity<Recommendation> generateRecommendation(
            @RequestBody RecommentationRequest request,
            Authentication authentication){
        String email = authentication.getName();
        Recommendation recommendation = recommendationService.generateRecommendation(request, email);
        return ResponseEntity.ok(recommendation);
    }

    @GetMapping("/user")
    public ResponseEntity<List<Recommendation>> getUserRecommendation(Authentication authentication){
        String email = authentication.getName();
        List<Recommendation> recommendationList = recommendationService.getUserRecommendation(email);
        return ResponseEntity.ok(recommendationList);
    }

    @GetMapping("/activity/{activityId}")
    public ResponseEntity<List<Recommendation>> getActivityRecommendation(@PathVariable String activityId){
        List<Recommendation> recommendationList = recommendationService.gerActivityRecommendation(activityId);
        return ResponseEntity.ok(recommendationList);
    }

}
