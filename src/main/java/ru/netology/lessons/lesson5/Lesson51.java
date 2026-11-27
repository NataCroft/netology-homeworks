package ru.netology.lessons.lesson5;

import java.util.ArrayList;

public class Lesson51 {
    public static void main(String[] args) {
//        int x = 10;
//        double d = 3.5F;
//        x +=10;
//        x--;
//        int y = x / 11;
//
//        Scanner scanner = new Scanner(System.in);
        ArrayList list = new ArrayList<>();
        list.add("Nata");
        list.add("Max");
        list.add("Mia");

        ArrayList list2 = new ArrayList<>();
        list2.add("Nata");
        list2.add("Max");
        list2.add("Mia");

        System.out.println(list);
        System.out.println(list2);
        System.out.println(list == list2); // просто сравнивает адреса
        System.out.println(list.equals(list2 )); // сравнивает значения, которые лежат в адресах
    }
}
