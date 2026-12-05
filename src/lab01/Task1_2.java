package lab01;

import java.util.Locale;
import java.util.Scanner;

public class Task1_2 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in).useLocale(Locale.US)) {
            System.out.print("Введіть дійсне число A: ");
            if (!scanner.hasNextDouble()) {
                System.err.println("Помилка: потрібно ввести дійсне число.");
                return;
            }
            double a = scanner.nextDouble();

            double a2 = a * a;      // 1-ше множення
            double a3 = a2 * a;     // 2-ге множення
            double a6 = a3 * a3;    // 3-тє множення
            double a7 = a6 * a;     // 4-те множення

            double expA6 = Math.exp(a6);
            double expA7 = Math.exp(a7);

            System.out.printf(Locale.US, "A^6 = %.6f%n", a6);
            System.out.printf(Locale.US, "A^7 = %.6f%n", a7);

            if (Double.isInfinite(expA6)) {
                System.out.println("e^(A^6) = переповнення типу double (Infinity)");
            } else {
                System.out.printf(Locale.US, "e^(A^6) = %.6e%n", expA6);
            }

            if (Double.isInfinite(expA7)) {
                System.out.println("e^(A^7) = переповнення типу double (Infinity)");
            } else {
                System.out.printf(Locale.US, "e^(A^7) = %.6e%n", expA7);
            }
        }
    }
}