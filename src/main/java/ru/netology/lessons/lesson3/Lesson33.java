package ru.netology.lessons.lesson3;

import java.util.Scanner;

public class Lesson33 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sum = 0;
        while (true) {
            System.out.println("Enter number or end");
            String input = scanner.nextLine();
            if (input.equals("end")) {                // проверить, что в input есть текст, равный end
                break;
            }
            int x = Integer.parseInt(input);
            sum += x;
        }
        System.out.println("Your summary: " + sum );
    }
}
