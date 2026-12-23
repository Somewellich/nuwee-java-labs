package lab05.task2;

import lab05.task2.model.FruitVegetable;
import lab05.task2.model.LeafyVegetable;
import lab05.task2.model.RootVegetable;
import lab05.task2.model.Vegetable;
import lab05.task2.service.Salad;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

public class ChefApp {
    public static void main(String[] args) {
        Salad salad = prepareChefSalad();

        try (Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)) {
            boolean running = true;
            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1" -> salad.printSalad();
                    case "2" -> {
                        salad.sortByCaloriesPer100g();
                        System.out.println("Інгредієнти відсортовано за калорійністю (ккал/100 г).");
                        salad.printSalad();
                    }
                    case "3" -> {
                        salad.sortByWeight();
                        System.out.println("Інгредієнти відсортовано за вагою (г).");
                        salad.printSalad();
                    }
                    case "4" -> handleCalorieSearch(scanner, salad);
                    case "0" -> {
                        System.out.println("Роботу завершено.");
                        running = false;
                    }
                    default -> System.out.println("Невідома команда. Оберіть пункт від 0 до 4.");
                }
            }
        }
    }

    private static Salad prepareChefSalad() {
        Salad salad = new Salad("Весняний від шефа");
        salad.addIngredient(new FruitVegetable("Помідор чері", 150, 18.0, false));
        salad.addIngredient(new FruitVegetable("Огірок свіжий", 120, 15.0, false));
        salad.addIngredient(new FruitVegetable("Перець болгарський", 90, 27.0, true));
        salad.addIngredient(new LeafyVegetable("Салат Айсберг", 80, 14.0, true));
        salad.addIngredient(new LeafyVegetable("Шпинат молодий", 50, 23.0, false));
        salad.addIngredient(new RootVegetable("Морква свіжа", 70, 41.0, true));
        salad.addIngredient(new RootVegetable("Редис", 60, 16.0, false));
        return salad;
    }

    private static void printMenu() {
        System.out.println("\n--- Меню шеф-кухаря ---");
        System.out.println("1. Показати склад салату та калорійність");
        System.out.println("2. Сортувати овочі за калорійністю (ккал/100 г)");
        System.out.println("3. Сортувати овочі за вагою (г)");
        System.out.println("4. Знайти овочі за діапазоном калорійності (ккал/100 г)");
        System.out.println("0. Вихід");
        System.out.print("Ваш вибір: ");
    }

    private static void handleCalorieSearch(Scanner scanner, Salad salad) {
        Double min = readDouble(scanner, "Введіть мінімальну калорійність (ккал/100 г): ");
        if (min == null) {
            return;
        }
        Double max = readDouble(scanner, "Введіть максимальну калорійність (ккал/100 г): ");
        if (max == null) {
            return;
        }
        if (min > max) {
            System.err.println("Помилка: мінімальне значення не може бути більшим за максимальне.");
            return;
        }

        List<Vegetable> found = salad.findByCaloriesPer100gRange(min, max);
        System.out.printf("%n--- Овочі з калорійністю в діапазоні [%.1f; %.1f] ккал/100 г ---%n", min, max);
        if (found.isEmpty()) {
            System.out.println("Овочів у вказаному діапазоні не знайдено.");
        } else {
            for (Vegetable v : found) {
                System.out.println(" - " + v);
            }
        }
    }

    private static Double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim().replace(',', '.');
        try {
            return Double.parseDouble(line);
        } catch (NumberFormatException e) {
            System.err.println("Помилка: \"" + line + "\" не є числом.");
            return null;
        }
    }
}