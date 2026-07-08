package com.gym.model;

import java.util.Date;
import java.util.UUID;

public class WorkoutPlan {
    private String workoutPlanId;
    private String memberId;
    private String trainerId;  // Added - which trainer created it
    private String name;
    private String description;
    private String exercises;  // Simplified - in real app use List<Exercise>
    private Date createdDate;
    private int durationWeeks;
    private String difficulty;
    
    // Constructor
    public WorkoutPlan() {
        this.workoutPlanId = UUID.randomUUID().toString();
        this.createdDate = new Date();
    }
    
    public WorkoutPlan(String memberId, String trainerId, String name, String description) {
        this.workoutPlanId = UUID.randomUUID().toString();
        this.memberId = memberId;
        this.trainerId = trainerId;
        this.name = name;
        this.description = description;
        this.createdDate = new Date();
    }
    
    // Getters and Setters
    public String getWorkoutPlanId() {
        return workoutPlanId;
    }
    
    public void setWorkoutPlanId(String workoutPlanId) {
        this.workoutPlanId = workoutPlanId;
    }
    
    public String getMemberId() {
        return memberId;
    }
    
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }
    
    public String getTrainerId() {
        return trainerId;
    }
    
    public void setTrainerId(String trainerId) {
        this.trainerId = trainerId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getExercises() {
        return exercises;
    }
    
    public void setExercises(String exercises) {
        this.exercises = exercises;
    }
    
    public Date getCreatedDate() {
        return createdDate;
    }
    
    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }
    
    public int getDurationWeeks() {
        return durationWeeks;
    }
    
    public void setDurationWeeks(int durationWeeks) {
        this.durationWeeks = durationWeeks;
    }
    
    public String getDifficulty() {
        return difficulty;
    }
    
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}
