package lab05.task1.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class Country {
    private final String name;
    private final City capital;
    private final List<Region> regions;

    public Country(String name, City capital, List<Region> regions) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва держави не може бути порожньою.");
        }
        if (capital == null) {
            throw new IllegalArgumentException("Столиця держави має бути вказана.");
        }
        if (regions == null || regions.isEmpty()) {
            throw new IllegalArgumentException("Держава має містити хоча б одну область.");
        }
        this.name = name.trim();
        this.capital = capital;
        this.regions = new ArrayList<>(regions);
    }

    public String getName() {
        return name;
    }

    public City getCapital() {
        return capital;
    }

    public List<Region> getRegions() {
        return Collections.unmodifiableList(regions);
    }

    public int getRegionCount() {
        return regions.size();
    }

    public double getTotalArea() {
        double sum = 0.0;
        for (Region region : regions) {
            sum += region.getTotalArea();
        }
        return sum;
    }

    public void printCapital() {
        System.out.println("Столиця: " + capital.getName() + " (населення: " + capital.getPopulation() + ")");
    }

    public void printRegionCount() {
        System.out.println("Кількість областей: " + getRegionCount());
    }

    public void printTotalArea() {
        System.out.printf(Locale.US, "Загальна площа держави: %.2f км²%n", getTotalArea());
    }

    public void printRegionalCenters() {
        System.out.println("Обласні центри:");
        for (Region region : regions) {
            System.out.println(" - " + region.getName() + ": " + region.getRegionalCenter().getName());
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Country other)) {
            return false;
        }
        return Objects.equals(name, other.name)
                && Objects.equals(capital, other.capital)
                && Objects.equals(regions, other.regions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, capital, regions);
    }

    @Override
    public String toString() {
        return String.format(
                Locale.US,
                "Country{назва='%s', столиця='%s', областей=%d, площа=%.2f км²}",
                name, capital.getName(), getRegionCount(), getTotalArea()
        );
    }
}