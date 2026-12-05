package lab02;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Вводьте цілі невід'ємні числа (кожне з нового рядка, 0 — завершення):");

            int count = 0;
            while (true) {
                if (!scanner.hasNextInt()) {
                    System.err.println("Помилка: очікується ціле число.");
                    return;
                }
                int value = scanner.nextInt();

                if (value == 0) {
                    break;
                }
                if (value < 0) {
                    System.err.println("Помилка: число має бути невід'ємним (>= 0).");
                    return;
                }
                count++;
            }

            System.out.println("Кількість членів послідовності: " + count);
        }
    }
}