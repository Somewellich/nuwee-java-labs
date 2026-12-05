package lab01;

import java.util.Locale;

public class Task2 {
    public static void main(String[] args) {
        final double a = 3.2;
        final double b = 17.5;
        final double x = -4.8;

        calculateAndPrint(a, b, x);
    }

    private static void calculateAndPrint(double a, double b, double x) {
        if (a <= 0) {
            System.err.println("Помилка: значення 'a' має бути більше нуля.");
            return;
        }

        double tanX = Math.tan(x);
        double sinRatio = Math.sin(x / a);

        if (sinRatio == 0.0) {
            System.err.println("Помилка: ділення на нуль у знаменнику sin^2(x / a).");
            return;
        }

        double y = b * Math.pow(tanX, 2) - a / Math.pow(sinRatio, 2);
        double d = a * Math.exp(-Math.sqrt(a)) * Math.cos((b * x) / a);

        System.out.printf(Locale.US, "Вхідні дані: a = %.1f, b = %.1f, x = %.1f%n", a, b, x);
        System.out.printf(Locale.US, "y = %.6f%n", y);
        System.out.printf(Locale.US, "d = %.6f%n", d);
    }
}