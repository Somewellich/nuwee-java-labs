package lab02;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введіть ціле число: ");
            if (!scanner.hasNextLong()) {
                System.err.println("Помилка: потрібно ввести ціле число.");
                return;
            }
            long number = scanner.nextLong();

            int digits;
            if (number == 0) {
                digits = 1;
            } else {
                digits = 0;
                for (long temp = number; temp != 0; temp /= 10) {
                    digits++;
                }
            }

            System.out.println("Кількість розрядів: " + digits);
        }
    }
}