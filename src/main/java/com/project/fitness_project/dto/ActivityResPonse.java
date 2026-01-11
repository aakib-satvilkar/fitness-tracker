package com.project.fitness_project.dto;

import com.project.fitness_project.model.ActivityType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivityResPonse {
    private String id;
    private String userId;   // String instead of User
    private ActivityType type;
    private Map<String,Object> addtionalMetrics;
    private Integer duration;
    private Integer caloriesBurned;
    private LocalDateTime startTime;
    private LocalDateTime createAt;
    private LocalDateTime updatedAt;
}
