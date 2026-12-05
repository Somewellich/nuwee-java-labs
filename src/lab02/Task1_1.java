package lab02;

import java.util.Scanner;

public class Task1_1 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введіть рік (від 1900 до 3000): ");
            if (!scanner.hasNextInt()) {
                System.err.println("Помилка: потрібно ввести ціле число.");
                return;
            }
            int year = scanner.nextInt();

            if (year < 1900 || year > 3000) {
                System.err.println("Помилка: рік має бути в межах від 1900 до 3000.");
                return;
            }

            boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            System.out.println(isLeap ? "Високосний" : "Звичайний");
        }
    }
}