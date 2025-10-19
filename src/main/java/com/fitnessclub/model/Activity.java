package com.fitnessclub.model;

import java.time.LocalDateTime;

public class Activity {
    private int id;
    private String name;
    private Trainer trainer; // Объект Trainer
    private LocalDateTime dateTime;
    private int maxParticipants;

    public Activity(int id, String name, Trainer trainer, LocalDateTime dateTime, int maxParticipants) {
        this.id = id;
        this.name = name;
        this.trainer = trainer;
        this.dateTime = dateTime;
        this.maxParticipants = maxParticipants;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public Trainer getTrainer() { return trainer; }
    public LocalDateTime getDateTime() { return dateTime; }
    public int getMaxParticipants() { return maxParticipants; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setTrainer(Trainer trainer) { this.trainer = trainer; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }
    public void setMaxParticipants(int maxParticipants) { this.maxParticipants = maxParticipants; }

    @Override
    public String toString() {
        return "Activity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", trainer=" + trainer.getFirstName() + " " + trainer.getLastName() +
                ", dateTime=" + dateTime +
                ", maxParticipants=" + maxParticipants +
                '}';
    }
}