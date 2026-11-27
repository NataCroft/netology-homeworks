package ru.netology.homeworks;

import java.util.Random;
import java.util.Scanner;

public class Lesson8Netology {

    public static final int SIZE = 8;

    public static void main(String[] args) {
        int[][] colors = new int[SIZE][SIZE];

        Random random = new Random();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                colors[i][j] = random.nextInt(256);
            }
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите угол поворота (90, 180 или 270):");
        int angle = scanner.nextInt();

        if (angle != 90 && angle != 180 && angle != 270) {
            System.out.println("Некорректный угол! Допустимы только 90, 180 или 270.");
            return;
        }

        System.out.println("Исходная матрица:");
        printMatrix(colors);

        int rotateCount = angle / 90;
        for (int i = 0; i < rotateCount; i++) {
            colors = rotate90(colors);
        }

        System.out.println("Матрица после поворота на " + angle + " градусов:");
        printMatrix(colors);
    }

    public static int[][] rotate90(int[][] matrix) {
        int[][] rotated = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                rotated[i][j] = matrix[SIZE - 1 - j][i];
            }
        }
        return rotated;
    }

    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.format("%4d", matrix[i][j]);
            }
            System.out.println();
        }
    }
}
