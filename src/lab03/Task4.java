package lab03;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введіть ціле число: ");
            if (!scanner.hasNextLong()) {
                System.err.println("Помилка: потрібно ввести ціле число.");
                return;
            }
            long number = scanner.nextLong();

            System.out.print("Число у зворотному порядку: ");
            printReversed(number);
            System.out.println();
        }
    }

    private static void printReversed(long number) {
        if (number < 0) {
            System.out.print("-");
        }
        printReversedDigits(number);
    }

    private static void printReversedDigits(long number) {
        System.out.print(Math.abs(number % 10));

        long remaining = number / 10;
        if (remaining != 0) {
            printReversedDigits(remaining);
        }
    }
}