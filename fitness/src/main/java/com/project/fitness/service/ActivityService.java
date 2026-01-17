package com.project.fitness.service;

import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.model.Activity;
import com.project.fitness.model.User;
import com.project.fitness.repo.ActivityRepository;
import com.project.fitness.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;

    // NOTE: We accept ActivityRequest (same DTO) but identify user via email from JWT
    public ActivityResponse trackActivity(ActivityRequest activityRequest, String email) {
        User user = userRepository.findByEmail(email);
        if (user == null) throw new RuntimeException("Invalid user: " + email);

        Activity activity = Activity.builder()
                .user(user)
                .activityType(activityRequest.getActivityType())
                .additionalMetrics(activityRequest.getAdditionalMetrics())
                .caloriesBurned(activityRequest.getCaloriesBurned())
                .startAt(activityRequest.getStartAt())
                .duration(activityRequest.getDuration())
                .build();
        Activity savedActivity = activityRepository.save(activity);
        return mapToResponse(savedActivity);
    }

    private ActivityResponse mapToResponse(Activity savedActivity) {
        ActivityResponse activityResponse = new ActivityResponse();
        activityResponse.setId(savedActivity.getId());
        activityResponse.setUserId(savedActivity.getUser().getId());
        activityResponse.setActivityType(savedActivity.getActivityType());
        activityResponse.setDuration(savedActivity.getDuration());
        activityResponse.setCaloriesBurned(savedActivity.getCaloriesBurned());
        activityResponse.setStartAt(savedActivity.getStartAt());
        activityResponse.setAdditionalMetrics(savedActivity.getAdditionalMetrics());
        activityResponse.setCreatedAt(savedActivity.getCreatedAt());
        activityResponse.setUpdatedAt(savedActivity.getUpdatedAt());
        return activityResponse;
    }

    public List<ActivityResponse> getUserActivities(String email) {
        User user = userRepository.findByEmail(email);
        if (user == null) throw new RuntimeException("User not found: " + email);

        List<Activity> activitiyList = activityRepository.findByUserId(user.getId());
        return activitiyList.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
}
