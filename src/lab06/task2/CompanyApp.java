package lab06.task2;

import lab06.task2.model.Employee;
import lab06.task2.model.Engineer;
import lab06.task2.model.Foreman;

import java.util.Locale;

public class CompanyApp {
    public static void main(String[] args) {
        Employee[] staff = {
                new Engineer("Гнатюк Олег", "Системний інженер", 42000.0, 3, 3500.0),
                new Engineer("Ткаченко Марина", "Інженер-проєктувальник", 38000.0, 2, 4000.0),
                new Foreman("Бондаренко Віктор", "Дільниця №1 (Монтаж)", 8, 250.0, 168, 6000.0),
                new Foreman("Савчук Андрій", "Дільниця №2 (Електромережі)", 5, 230.0, 160, 4500.0)
        };

        System.out.println("=== Робочий процес співробітників ===");
        double totalPayroll = 0.0;

        for (Employee employee : staff) {
            System.out.println(employee.getSummary());
            employee.performWork();

            // Демонстрація pattern matching for instanceof (Java 21) для специфічних дій ролі
            if (employee instanceof Engineer engineer) {
                engineer.reviewTechnicalDocumentation();
            } else if (employee instanceof Foreman foreman) {
                foreman.conductSafetyBriefing();
            }

            totalPayroll += employee.calculateMonthlySalary();
            System.out.println();
        }

        System.out.printf(Locale.US, "Загальний фонд оплати праці: %.2f грн%n", totalPayroll);
    }
}