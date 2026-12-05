package lab02;

import java.util.Scanner;

public class Task1_2 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введіть ціле число: ");
            if (!scanner.hasNextInt()) {
                System.err.println("Помилка: потрібно ввести ціле число.");
                return;
            }
            int x = scanner.nextInt();

            boolean inRange = (x > -15 && x <= 12)
                    || (x > 14 && x < 17)
                    || (x >= 19);

            System.out.println(inRange ? "True" : "False");
        }
    }
}