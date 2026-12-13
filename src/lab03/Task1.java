package lab03;

import java.util.Arrays;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int size = readArraySize(scanner);
            if (size <= 0) {
                return;
            }

            int[] numbers = generateRandomArray(size);
            printArray(numbers);

            int shortest = findShortestNumber(numbers);
            int longest = findLongestNumber(numbers);

            System.out.printf("Найкоротше число: %d (довжина: %d)%n", shortest, countDigits(shortest));
            System.out.printf("Найдовше число: %d (довжина: %d)%n", longest, countDigits(longest));
        }
    }

    private static int readArraySize(Scanner scanner) {
        System.out.print("Введіть розмір масиву (додатне ціле число): ");
        if (!scanner.hasNextInt()) {
            System.err.println("Помилка: потрібно ввести ціле число.");
            return -1;
        }
        int size = scanner.nextInt();
        if (size <= 0) {
            System.err.println("Помилка: розмір масиву має бути більше нуля.");
            return -1;
        }
        return size;
    }

    private static int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            int digits = 1 + (int) (Math.random() * 5);
            int min = (digits == 1) ? 0 : (int) Math.pow(10, digits - 1);
            int max = (int) Math.pow(10, digits) - 1;
            array[i] = min + (int) (Math.random() * (max - min + 1));
        }
        return array;
    }

    private static void printArray(int[] array) {
        System.out.println("Згенерований масив: " + Arrays.toString(array));
    }

    private static int countDigits(int number) {
        if (number == 0) {
            return 1;
        }
        int digits = 0;
        for (int temp = number; temp != 0; temp /= 10) {
            digits++;
        }
        return digits;
    }

    private static int findShortestNumber(int[] array) {
        int shortest = array[0];
        int minLength = countDigits(shortest);

        for (int i = 1; i < array.length; i++) {
            int currentLength = countDigits(array[i]);
            if (currentLength < minLength) {
                minLength = currentLength;
                shortest = array[i];
            }
        }
        return shortest;
    }

    private static int findLongestNumber(int[] array) {
        int longest = array[0];
        int maxLength = countDigits(longest);

        for (int i = 1; i < array.length; i++) {
            int currentLength = countDigits(array[i]);
            if (currentLength > maxLength) {
                maxLength = currentLength;
                longest = array[i];
            }
        }
        return longest;
    }
}