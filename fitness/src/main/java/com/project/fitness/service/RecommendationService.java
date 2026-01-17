package com.project.fitness.service;

import com.project.fitness.dto.RecommentationRequest;
import com.project.fitness.model.Activity;
import com.project.fitness.model.Recommendation;
import com.project.fitness.model.User;
import com.project.fitness.repo.ActivityRepository;
import com.project.fitness.repo.RecommendationRepository;
import com.project.fitness.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final UserRepository userRepository;
    private final ActivityRepository activityRepository;
    private final RecommendationRepository recommendationRepository;

    // Use authenticated user's email passed from controller
    public Recommendation generateRecommendation(RecommentationRequest request, String email) {
        User user = userRepository.findByEmail(email);
        if (user == null) throw new RuntimeException("User Not Found " + email);

        Activity activity = activityRepository.findById(request.getActivityId())
                .orElseThrow(() -> new RuntimeException("Activity Not Found " + request.getActivityId()));

        Recommendation recommendation = Recommendation.builder()
                .user(user)
                .activity(activity)
                .improvements(request.getImprovements())
                .suggenstion(request.getSuggestions())
                .safety(request.getSafety())
                .build();

        return recommendationRepository.save(recommendation);
    }

    public List<Recommendation> getUserRecommendation(String email) {
        User user = userRepository.findByEmail(email);
        if (user == null) throw new RuntimeException("User Not Found " + email);
        return recommendationRepository.findByUserId(user.getId());
    }

    public List<Recommendation> gerActivityRecommendation(String activityId) {
        return recommendationRepository.findByActivityId(activityId);
    }
}
