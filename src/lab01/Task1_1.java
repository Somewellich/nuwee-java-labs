package lab01;

import java.util.Locale;
import java.util.Scanner;

public class Task1_1 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in).useLocale(Locale.US)) {
            System.out.print("Введіть довжину першого катета (a): ");
            if (!scanner.hasNextDouble()) {
                System.err.println("Помилка: потрібно ввести число.");
                return;
            }
            double a = scanner.nextDouble();

            System.out.print("Введіть довжину другого катета (b): ");
            if (!scanner.hasNextDouble()) {
                System.err.println("Помилка: потрібно ввести число.");
                return;
            }
            double b = scanner.nextDouble();

            if (a <= 0 || b <= 0) {
                System.err.println("Помилка: довжини катетів мають бути додатними числами.");
                return;
            }

            double hypotenuse = Math.hypot(a, b);
            double area = (a * b) / 2.0;

            System.out.printf(Locale.US, "Гіпотенуза (c): %.4f%n", hypotenuse);
            System.out.printf(Locale.US, "Площа (S): %.4f%n", area);
        }
    }
}