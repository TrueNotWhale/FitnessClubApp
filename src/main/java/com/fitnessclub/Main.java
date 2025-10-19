package com.fitnessclub;

import com.fitnessclub.model.Activity;
import com.fitnessclub.model.Client;
import com.fitnessclub.model.Trainer;
import com.fitnessclub.service.FitnessClubService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;
import java.util.Optional; // Для поиска тренера

public class Main {
    public static void main(String[] args) {
        FitnessClubService service = new FitnessClubService();

        // Добавление тестовых данных
        Trainer trainer1 = new Trainer(1, "Иван", "Петров", "Йога");
        Trainer trainer2 = new Trainer(2, "Анна", "Сидорова", "Силовые тренировки");
        service.addTrainer(trainer1);
        service.addTrainer(trainer2);

        Client client1 = new Client(101, "Ольга", "Иванова", "olga@example.com", "Basic");
        Client client2 = new Client(102, "Сергей", "Козлов", "sergey@example.com", "Premium");
        Client client3 = new Client(103, "Елена", "Смирнова", "elena@example.com", "Basic");
        service.addClient(client1);
        service.addClient(client2);
        service.addClient(client3);

        Activity activity1 = new Activity(201, "Утренняя Йога", trainer1, LocalDateTime.of(2025, 11, 1, 8, 0), 15);
        Activity activity2 = new Activity(202, "HIIT Тренировка", trainer2, LocalDateTime.of(2025, 11, 1, 10, 0), 20);
        Activity activity3 = new Activity(203, "Вечерняя Йога", trainer1, LocalDateTime.of(2025, 11, 1, 18, 0), 10);
        service.addActivity(activity1);
        service.addActivity(activity2);
        service.addActivity(activity3);

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Меню Фитнес-клуба ---");
            System.out.println("1. Найти занятия по тренеру");
            System.out.println("2. Отфильтровать клиентов по абонементу");
            System.out.println("0. Выход");
            System.out.print("Выберите операцию: ");
            // Обработка возможного исключения при вводе нечислового значения
            while (!scanner.hasNextInt()) {
                System.out.println("Некорректный ввод. Пожалуйста, введите число.");
                scanner.next(); // очистка некорректного ввода
                System.out.print("Выберите операцию: ");
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Введите фамилию тренера для поиска занятий: ");
                    String trainerLastName = scanner.nextLine();
                    // Ищем тренера по фамилии (упрощенно, можно было бы по ID)
                    Optional<Trainer> foundTrainerOptional = service.getAllTrainers().stream()
                            .filter(t -> t.getLastName().equalsIgnoreCase(trainerLastName))
                            .findFirst();

                    if (foundTrainerOptional.isPresent()) {
                        Trainer foundTrainer = foundTrainerOptional.get();
                        List<Activity> activitiesByTrainer = service.findActivitiesByTrainer(foundTrainer);
                        if (!activitiesByTrainer.isEmpty()) {
                            System.out.println("Занятия с тренером " + foundTrainer.getFirstName() + " " + foundTrainer.getLastName() + ":");
                            activitiesByTrainer.forEach(System.out::println);
                        } else {
                            System.out.println("Занятий с этим тренером не найдено.");
                        }
                    } else {
                        System.out.println("Тренер с такой фамилией не найден.");
                    }
                    break;
                case 2:
                    System.out.print("Введите тип абонемента для фильтрации клиентов (например, Basic, Premium): ");
                    String subscriptionType = scanner.nextLine();
                    List<Client> filteredClients = service.filterClientsBySubscription(subscriptionType);
                    if (!filteredClients.isEmpty()) {
                        System.out.println("Клиенты с абонементом '" + subscriptionType + "':");
                        filteredClients.forEach(System.out::println);
                    } else {
                        System.out.println("Клиенты с таким типом абонемента не найдены.");
                    }
                    break;
                case 0:
                    System.out.println("Выход из программы. До свидания!");
                    break;
                default:
                    System.out.println("Неверный выбор. Пожалуйста, попробуйте снова.");
            }
        } while (choice != 0);

        scanner.close();
    }
}