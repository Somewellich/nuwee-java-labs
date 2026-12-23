package lab05.task1.model;

import java.util.Objects;

public class City {
    private final String name;
    private final int population;
    private final double areaKm2;

    public City(String name, int population, double areaKm2) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва міста не може бути порожньою.");
        }
        if (population < 0) {
            throw new IllegalArgumentException("Населення не може бути від'ємним.");
        }
        if (areaKm2 <= 0) {
            throw new IllegalArgumentException("Площа міста має бути додатним числом.");
        }
        this.name = name.trim();
        this.population = population;
        this.areaKm2 = areaKm2;
    }

    public String getName() {
        return name;
    }

    public int getPopulation() {
        return population;
    }

    public double getAreaKm2() {
        return areaKm2;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof City other)) {
            return false;
        }
        return population == other.population
                && Double.compare(other.areaKm2, areaKm2) == 0
                && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, population, areaKm2);
    }

    @Override
    public String toString() {
        return String.format("City{назва='%s', населення=%d, площа=%.2f км²}", name, population, areaKm2);
    }
}