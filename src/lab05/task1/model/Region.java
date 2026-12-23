package lab05.task1.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Region {
    private final String name;
    private final City regionalCenter;
    private final List<District> districts;

    public Region(String name, City regionalCenter, List<District> districts) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва області не може бути порожньою.");
        }
        if (regionalCenter == null) {
            throw new IllegalArgumentException("Обласний центр має бути вказаний.");
        }
        if (districts == null || districts.isEmpty()) {
            throw new IllegalArgumentException("Область має містити хоча б один район.");
        }
        this.name = name.trim();
        this.regionalCenter = regionalCenter;
        this.districts = new ArrayList<>(districts);
    }

    public String getName() {
        return name;
    }

    public City getRegionalCenter() {
        return regionalCenter;
    }

    public List<District> getDistricts() {
        return Collections.unmodifiableList(districts);
    }

    public double getTotalArea() {
        double sum = 0.0;
        for (District district : districts) {
            sum += district.getAreaKm2();
        }
        return sum;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Region other)) {
            return false;
        }
        return Objects.equals(name, other.name)
                && Objects.equals(regionalCenter, other.regionalCenter)
                && Objects.equals(districts, other.districts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, regionalCenter, districts);
    }

    @Override
    public String toString() {
        return String.format(
                "Region{назва='%s', центр='%s', районів=%d, площа=%.2f км²}",
                name, regionalCenter.getName(), districts.size(), getTotalArea()
        );
    }
}