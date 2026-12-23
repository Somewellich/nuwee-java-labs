package lab05.task1.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class District {
    private final String name;
    private final double areaKm2;
    private final List<City> cities;

    public District(String name, double areaKm2, List<City> cities) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва району не може бути порожньою.");
        }
        if (areaKm2 <= 0) {
            throw new IllegalArgumentException("Площа району має бути додатним числом.");
        }
        if (cities == null || cities.isEmpty()) {
            throw new IllegalArgumentException("Район має містити хоча б одне місто.");
        }
        this.name = name.trim();
        this.areaKm2 = areaKm2;
        this.cities = new ArrayList<>(cities);
    }

    public String getName() {
        return name;
    }

    public double getAreaKm2() {
        return areaKm2;
    }

    public List<City> getCities() {
        return Collections.unmodifiableList(cities);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof District other)) {
            return false;
        }
        return Double.compare(other.areaKm2, areaKm2) == 0
                && Objects.equals(name, other.name)
                && Objects.equals(cities, other.cities);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, areaKm2, cities);
    }

    @Override
    public String toString() {
        return String.format("District{назва='%s', площа=%.2f км², міст=%d}", name, areaKm2, cities.size());
    }
}