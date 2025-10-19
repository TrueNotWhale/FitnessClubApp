package com.fitnessclub.service;

import com.fitnessclub.model.Activity;
import com.fitnessclub.model.Client;
import com.fitnessclub.model.Trainer;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FitnessClubService {
    private List<Client> clients;
    private List<Trainer> trainers;
    private List<Activity> activities;

    public FitnessClubService() {
        this.clients = new ArrayList<>();
        this.trainers = new ArrayList<>();
        this.activities = new ArrayList<>();
    }

    // Методы для добавления сущностей
    public void addClient(Client client) {
        clients.add(client);
    }

    public void addTrainer(Trainer trainer) {
        trainers.add(trainer);
    }

    public void addActivity(Activity activity) {
        activities.add(activity);
    }

    // Операция: поиск занятий по тренеру
    // Принимает объект Trainer для точного сравнения по ID
    public List<Activity> findActivitiesByTrainer(Trainer trainer) {
        if (trainer == null) {
            return new ArrayList<>();
        }
        return activities.stream()
                .filter(a -> a.getTrainer() != null && a.getTrainer().equals(trainer))
                .collect(Collectors.toList());
    }

    // Операция: фильтрация клиентов по типу абонемента
    public List<Client> filterClientsBySubscription(String subscriptionType) {
        if (subscriptionType == null || subscriptionType.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return clients.stream()
                .filter(c -> c.getSubscriptionType() != null &&
                        c.getSubscriptionType().equalsIgnoreCase(subscriptionType))
                .collect(Collectors.toList());
    }

    // Дополнительные методы для получения всех сущностей (полезно для UI)
    public List<Client> getAllClients() {
        return new ArrayList<>(clients); // Возвращаем копию для инкапсуляции
    }

    public List<Trainer> getAllTrainers() {
        return new ArrayList<>(trainers);
    }

    public List<Activity> getAllActivities() {
        return new ArrayList<>(activities);
    }
}