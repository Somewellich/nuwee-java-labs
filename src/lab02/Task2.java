package lab02;

import java.util.Locale;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in).useLocale(Locale.US)) {
            System.out.print("Введіть число x: ");
            if (!scanner.hasNextDouble()) {
                System.err.println("Помилка: потрібно ввести число.");
                return;
            }
            double x = scanner.nextDouble();

            int sign;
            if (x > 0) {
                sign = 1;
            } else if (x < 0) {
                sign = -1;
            } else {
                sign = 0;
            }

            System.out.println("sign(x) = " + sign);
        }
    }
}