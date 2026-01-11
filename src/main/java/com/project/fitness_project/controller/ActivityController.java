
//    @GetMapping
//    public ResponseEntity<List<ActivityResPonse>>  trackActivity(){
//
//    }
package com.project.fitness_project.controller;

import com.project.fitness_project.dto.ActivityRequest;
import com.project.fitness_project.dto.ActivityResPonse;
import com.project.fitness_project.model.User;
import com.project.fitness_project.service.ActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activity")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityService activityService;

    @PostMapping
    public ResponseEntity<ActivityResPonse> createtrack(@RequestBody ActivityRequest activityRequest){
        return ResponseEntity.ok(activityService.trackActivity(activityRequest));
    }
    @GetMapping
    public ResponseEntity<List<ActivityResPonse>> getuserActivity(@RequestHeader(value="x-User-Id") String userId){
        return ResponseEntity.ok(activityService.getAll(userId));
    }
}

