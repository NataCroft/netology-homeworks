package ru.netology.lessons.lesson7;

import java.util.Scanner;

public class Lesson74 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] temps = new int[30];
        boolean[] isFielld = new boolean[30];
        while (true){
            System.out.println("Введи два числа: дата температура");
            String input = scanner.nextLine();
            if ("end".equals(input)){
                break;
            }
           String[] parts = input.split(" ");
            int day = Integer.parseInt(parts[0]) - 1;
            int t = Integer.parseInt(parts[1]);
            temps[day] = t;
            isFielld[day] = true;

            double sum = 0;
            for (int tt: temps){
                sum += tt;
            }
            int cnt = 0;
            for (boolean f: isFielld){
                if (f){
                    cnt++;
                }
            }
            System.out.println("Средняя темп: " + (sum /cnt));
        }
    }
}
