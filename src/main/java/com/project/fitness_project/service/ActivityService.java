package com.project.fitness_project.service;

import com.project.fitness_project.dto.ActivityRequest;
import com.project.fitness_project.dto.ActivityResPonse;
import com.project.fitness_project.model.Activity;
import com.project.fitness_project.model.User;
import com.project.fitness_project.repository.ActivityRepository;
import com.project.fitness_project.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;

    public ActivityResPonse trackActivity(ActivityRequest activityRequest) {

        User user = userRepository.findById(activityRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("Invalid user"));

        Activity activity = Activity.builder()
                .user(user)
                .type(activityRequest.getType())
                .duration(activityRequest.getDuration())
                .caloriesBurned(activityRequest.getCaloriesBurned())
                .startTime(activityRequest.getStartTime())
                .addtionalMetrics(activityRequest.getAddtionalMetrics())
                .build();

        Activity saved = activityRepository.save(activity);

        return maptoResponse(saved);

//        return new ActivityResPonse(
//                saved.getId(),                // Activity ID is already String
//                saved.getUser().getId().toString(), // ✅ Convert UUID to String
//                saved.getType(),
//                saved.getAddtionalMetrics(),
//                saved.getDuration(),
//                saved.getCaloriesBurned(),
//                saved.getStartTime(),
//                saved.getCreateAt(),
//                saved.getUpdatedAt()
//        );

    }

    private ActivityResPonse maptoResponse(Activity activity) {
        ActivityResPonse resPonse=new ActivityResPonse();
        resPonse.setId(activity.getId());
        resPonse.setUserId(activity.getUser().getId().toString());
        resPonse.setType(activity.getType());
        resPonse.setDuration(activity.getDuration());
        resPonse.setCaloriesBurned(activity.getCaloriesBurned());
        resPonse.setStartTime(activity.getStartTime());
        resPonse.setAddtionalMetrics(activity.getAddtionalMetrics());
        resPonse.setCreateAt(activity.getCreateAt());
        resPonse.setUpdatedAt(activity.getUpdatedAt());
        return resPonse;

    }

    public  List<ActivityResPonse> getAll(String userId) {
        List<Activity> byUserId = activityRepository.findByUserId(userId);
        //now task is to convet all list to activityResponse
        return byUserId.stream().map(this::maptoResponse).collect(Collectors.toList());


    }
}
