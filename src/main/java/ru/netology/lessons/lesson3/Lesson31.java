package ru.netology.lessons.lesson3;

public class Lesson31 {
    public static void main(String[] args) {
//        task1();
//        task2();
//        task3();
        task4();
        task5();
    }

    public static void task1() {
        System.out.println(("hello "));
        int x = -10;
        if (x > 0) {
            System.out.println("X - positive");
        } else {
            System.out.println("X - negative");
        }
        System.out.println("Bye ");
    }

    public static void task2() {
        int x = 100;
        if (x == 100) {
            System.out.println("x - 100");
        }
    }

    public static void task3() {
        String name = "Pete";
        if (name.equals("Ola")) {
            System.out.println("x - 100");
        }
    }

    public static void task4() {
        int x = 5;
        if (x == 2) {
            System.out.println("Bad");
        } else if (x == 3) {
            System.out.println("Bad");
        } else if (x == 4) {
            System.out.println("Normal");
        } else if (x == 5) {
            System.out.println("Good");
        } else {
            System.out.println("Incorrect");
        }

        switch (x) {
            case 2:
                System.out.println("Bad");
                break;
            case 3:
                System.out.println("Bad");
                break;
            case 4:
                System.out.println("Normal");
                break;
            case 5:
                System.out.println("Good ");
                break;
            default:
                System.out.println("Incorrect");
        }
    }

    public static void task5() {
        int x = 13;
        int y;
        if (x > 0) {
           y = 1;
        } else {
            y = -1;
        }
        System.out.println(y);

        int yy = (x > 0) ? 1: -1; //тернарный оператор
    }
}
