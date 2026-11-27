package ru.netology.homeworks;

import java.util.Scanner;

public class Lesson7Netology {

    public static void main(String[] args) {
        String[] products = {"Хлеб", "Яблоки", "Молоко", "Гречневая крупа"};
        int[] prices = {50, 120, 80, 100};

        int[] purchases = new int[products.length];

        int sumProducts = 0;

        System.out.println("Список возможных товаров для покупки:");
        for (int i = 0; i < products.length; i++) {
            System.out.println((i + 1) + ". " + products[i] + " " + prices[i] + " руб/шт");
        }

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Выберите товар и количество или введите end:");
            String inputString = scanner.nextLine();

            if (inputString.equals("end")) {
                break;
            }

            String[] parts = inputString.split(" ");
            int productNumber = Integer.parseInt(parts[0]) - 1;
            int productCount = Integer.parseInt(parts[1]);

            if (productNumber < 0 || productNumber >= products.length) {
                System.out.println("Нет товара с таким номером, попробуйте ещё раз.");
                continue;
            }
            if (productCount <= 0) {
                System.out.println("Количество должно быть больше нуля, попробуйте ещё раз.");
                continue;
            }

            purchases[productNumber] += productCount;

            int currentPrice = prices[productNumber];
            sumProducts += currentPrice * productCount;
        }

        System.out.println("Ваша корзина:");
        for (int i = 0; i < products.length; i++) {
            if (purchases[i] > 0) {
                System.out.println(
                        products[i] + " " + purchases[i] + " шт "
                                + prices[i] + " руб/шт "
                                + (purchases[i] * prices[i]) + " руб в сумме");
            }
        }
        System.out.println("Итого " + sumProducts + " руб");
    }
}
