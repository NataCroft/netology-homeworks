package ru.netology.lessons.lesson3;

import static ru.netology.lessons.lesson3.Lesson31.task1;

public class Lesson32 {
    public static void main(String[] args) throws Exception {
        task1();
        task2();
    }

    public static void task1() throws Exception {
        int x = 0;
//        x += 1; увеличение/уменьшение
//        x++;
//        x-=1;
//        x--;
        while (x < 3000) {
            x++;
            if (x % 2 == 0) { //проверка на то, что число четное
                continue;
            }
            if (x > 50) {
                break;
            }
            System.out.println("Hello" + x + "!");
            Thread.sleep(300);
        }
//        do {
// сначала цикл, потом условие
//        } while (x < 1000);
    }

    public static void task2() throws Exception {
        int x =0;
        while (x < 10){
            System.out.println(x);
            x++;
        }
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }
    }
}
