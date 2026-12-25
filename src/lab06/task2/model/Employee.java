package lab06.task2.model;

import java.util.Locale;

public interface Employee {
    String getFullName();

    String getPosition();

    void performWork();

    double calculateMonthlySalary();

    default String getSummary() {
        return String.format(
                Locale.US,
                "%s (%s) | Місячна зарплата: %.2f грн",
                getFullName(),
                getPosition(),
                calculateMonthlySalary()
        );
    }
}