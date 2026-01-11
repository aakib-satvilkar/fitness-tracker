package com.project.fitness_project.controller;

import com.project.fitness_project.dto.RecommendationRequest;
import com.project.fitness_project.model.Recommendation;
import com.project.fitness_project.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendation")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    @PostMapping("/generate")
    public ResponseEntity<Recommendation> generateRecommendation(
            @RequestBody RecommendationRequest request
    ) {
        Recommendation recommendation =
                recommendationService.generateRecommendation(request);

        return ResponseEntity.ok(recommendation);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Recommendation>> getAllUserActivity(
            @PathVariable String userId
    ) {
        List<Recommendation> recommendations =
                recommendationService.getUserRecommendation(userId);

        return ResponseEntity.ok(recommendations);
    }

    @GetMapping("/activity/{activityId}")
    public ResponseEntity<List<Recommendation>> getAllActivity(
            @PathVariable String activityId
    ) {
        List<Recommendation> recommendations =
                recommendationService.getActivityRecommendation(activityId);

        return ResponseEntity.ok(recommendations);
    }
}
