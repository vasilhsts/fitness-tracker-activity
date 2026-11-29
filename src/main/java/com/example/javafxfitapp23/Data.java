package com.example.javafxfitapp23;
import java.time.LocalDateTime;
public class Data {
    private int sleephours;
    private String username;
    private String password;
    private int steps;
    private double calories;
    private LocalDateTime time;
    private int goals;

    public Data(int sleephours,int steps,double calories){
        this.calories=calories;
        this.steps=steps;
        this.sleephours=sleephours;
    }

    public double getCalories() {
        return calories;
    }
    public String getUsername(){
        return username;
    }
    public void setUsername(String username){
        this.username=username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public int getSteps() {
        return steps;
    }

    public void setGoals(int goals) {
        this.goals = goals;
    }

    public int getGoals() {
        return goals;
    }

    public int getSleephours() {
        return sleephours;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    public void setHeartrate(int sleephours) {
        this.sleephours = sleephours;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }
}
