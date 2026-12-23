package lab05.task2.service;

import lab05.task2.model.Vegetable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class Salad {
    private final String title;
    private final List<Vegetable> ingredients = new ArrayList<>();

    public Salad(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Назва салату не може бути порожньою.");
        }
        this.title = title.trim();
    }

    public String getTitle() {
        return title;
    }

    public void addIngredient(Vegetable vegetable) {
        if (vegetable == null) {
            throw new IllegalArgumentException("Інгредієнт не може бути null.");
        }
        ingredients.add(vegetable);
    }

    public List<Vegetable> getIngredients() {
        return Collections.unmodifiableList(ingredients);
    }

    public double calculateTotalWeight() {
        double total = 0.0;
        for (Vegetable v : ingredients) {
            total += v.getWeightGrams();
        }
        return total;
    }

    public double calculateTotalCalories() {
        double total = 0.0;
        for (Vegetable v : ingredients) {
            total += v.getTotalCalories();
        }
        return total;
    }

    public void sortByCaloriesPer100g() {
        ingredients.sort(Comparator.comparingDouble(Vegetable::getCaloriesPer100g));
    }

    public void sortByWeight() {
        ingredients.sort(Comparator.comparingDouble(Vegetable::getWeightGrams));
    }

    public List<Vegetable> findByCaloriesPer100gRange(double minCalories, double maxCalories) {
        if (minCalories > maxCalories) {
            throw new IllegalArgumentException("Мінімальна калорійність не може перевищувати максимальну.");
        }
        List<Vegetable> result = new ArrayList<>();
        for (Vegetable v : ingredients) {
            double kcal = v.getCaloriesPer100g();
            if (kcal >= minCalories && kcal <= maxCalories) {
                result.add(v);
            }
        }
        return result;
    }

    public void printSalad() {
        System.out.println("\n=== Салат \"" + title + "\" ===");
        for (int i = 0; i < ingredients.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, ingredients.get(i));
        }
        System.out.printf(
                Locale.US,
                "Загальна вага: %.0f г | Загальна калорійність: %.1f ккал%n",
                calculateTotalWeight(),
                calculateTotalCalories()
        );
    }
}