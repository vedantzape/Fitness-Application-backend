package com.project.fitness.controller;

import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.service.ActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityService activityService;

    @PostMapping
    public ResponseEntity<ActivityResponse> trackActivity(
            @RequestBody ActivityRequest activityRequest,
            Authentication authentication){
        // Ignore any userId client sent. Use authenticated user instead.
        String email = authentication.getName();
        return ResponseEntity.ok(activityService.trackActivity(activityRequest, email));
    }

    @GetMapping
    public ResponseEntity<List<ActivityResponse>> getUserActivities(Authentication authentication){
        String email = authentication.getName();
        return ResponseEntity.ok(activityService.getUserActivities(email));
    }

}
