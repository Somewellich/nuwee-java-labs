package lab03;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введіть ціле число для виведення його таблиці множення: ");
            if (!scanner.hasNextInt()) {
                System.err.println("Помилка: потрібно ввести ціле число.");
                return;
            }
            int userNumber = scanner.nextInt();

            System.out.println("\n--- Таблиця множення для введеного числа ---");
            printMultiplicationTable(userNumber);

            System.out.println("\n--- Таблиця множення для всіх чисел від 2 до 9 ---");
            for (int i = 2; i <= 9; i++) {
                printMultiplicationTable(i);
                System.out.println();
            }
        }
    }

    private static void printMultiplicationTable(int number) {
        System.out.println("Таблиця множення для " + number + ":");
        for (int multiplier = 1; multiplier <= 10; multiplier++) {
            System.out.printf("%d x %2d = %d%n", number, multiplier, number * multiplier);
        }
    }
}