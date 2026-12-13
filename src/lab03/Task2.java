package lab03;

import java.util.OptionalInt;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int n = readMatrixSize(scanner);
            if (n <= 0) {
                return;
            }

            int[][] matrix = generateMatrix(n);
            System.out.println("Згенерована матриця " + n + "x" + n + ":");
            printMatrix(matrix);

            int totalSum = calculateTotalSumBetweenPositives(matrix);
            System.out.println("Загальна сума елементів між 1-м і 2-м додатними у всіх рядках: " + totalSum);
        }
    }

    private static int readMatrixSize(Scanner scanner) {
        System.out.print("Введіть розмірність матриці n (додатне ціле число): ");
        if (!scanner.hasNextInt()) {
            System.err.println("Помилка: потрібно ввести ціле число.");
            return -1;
        }
        int n = scanner.nextInt();
        if (n <= 0) {
            System.err.println("Помилка: розмірність n має бути більше нуля.");
            return -1;
        }
        return n;
    }

    private static int[][] generateMatrix(int n) {
        int[][] matrix = new int[n][n];
        int range = 2 * n + 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = (int) (Math.random() * range) - n;
            }
        }
        return matrix;
    }

    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.printf("%5d", value);
            }
            System.out.println();
        }
    }

    private static OptionalInt sumBetweenFirstTwoPositives(int[] row) {
        int firstPos = -1;
        int secondPos = -1;

        for (int j = 0; j < row.length; j++) {
            if (row[j] > 0) {
                if (firstPos == -1) {
                    firstPos = j;
                } else {
                    secondPos = j;
                    break;
                }
            }
        }

        if (secondPos == -1) {
            return OptionalInt.empty();
        }

        int sum = 0;
        for (int j = firstPos + 1; j < secondPos; j++) {
            sum += row[j];
        }
        return OptionalInt.of(sum);
    }

    private static int calculateTotalSumBetweenPositives(int[][] matrix) {
        int totalSum = 0;
        for (int i = 0; i < matrix.length; i++) {
            OptionalInt rowSum = sumBetweenFirstTwoPositives(matrix[i]);
            if (rowSum.isPresent()) {
                System.out.printf("Рядок %d: сума = %d%n", i + 1, rowSum.getAsInt());
                totalSum += rowSum.getAsInt();
            } else {
                System.out.printf("Рядок %d: менше двох додатних елементів (пропущено)%n", i + 1);
            }
        }
        return totalSum;
    }
}