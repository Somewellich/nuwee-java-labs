package lab05.task2.model;

import java.util.Locale;
import java.util.Objects;

public class Vegetable {
    private final String name;
    private final double weightGrams;
    private final double caloriesPer100g;

    public Vegetable(String name, double weightGrams, double caloriesPer100g) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва овоча не може бути порожньою.");
        }
        if (weightGrams <= 0) {
            throw new IllegalArgumentException("Вага овоча має бути додатним числом.");
        }
        if (caloriesPer100g < 0) {
            throw new IllegalArgumentException("Калорійність не може бути від'ємною.");
        }
        this.name = name.trim();
        this.weightGrams = weightGrams;
        this.caloriesPer100g = caloriesPer100g;
    }

    public String getName() {
        return name;
    }

    public double getWeightGrams() {
        return weightGrams;
    }

    public double getCaloriesPer100g() {
        return caloriesPer100g;
    }

    public double getTotalCalories() {
        return (weightGrams / 100.0) * caloriesPer100g;
    }

    public String getCategory() {
        return "Загальний овоч";
    }

    public String getPreparationStep() {
        return "Помити та нарізати";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Vegetable other = (Vegetable) o;
        return Double.compare(other.weightGrams, weightGrams) == 0
                && Double.compare(other.caloriesPer100g, caloriesPer100g) == 0
                && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, weightGrams, caloriesPer100g);
    }

    @Override
    public String toString() {
        return String.format(
                Locale.US,
                "%s [%s] | вага: %.0f г | %.1f ккал/100 г | у порції: %.1f ккал | підготовка: %s",
                name, getCategory(), weightGrams, caloriesPer100g, getTotalCalories(), getPreparationStep()
        );
    }
}