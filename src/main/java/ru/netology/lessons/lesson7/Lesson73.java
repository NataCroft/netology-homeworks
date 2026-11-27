package ru.netology.lessons.lesson7;

import java.util.Arrays;

public class Lesson73 {
    public static void main(String[] args) {
        String[] names = {
                "Pete",
                "Ol",
                "Ann",
                "Paul",
                "Oleg"
        };

        for (int i = 0; i < names.length; i++) { //length - любой размер массива
            if (!names[i].startsWith("P")) {
                System.out.println(names[i]);
            }
        }
        for (String name : names) {
            if (!name.startsWith("P")) {
                System.out.println(name);
            }
        }

        Arrays.sort(names);
        System.out.println(Arrays.toString(names));

        String[] names2 = names.clone();
        names2[0] = null;
        System.out.println(Arrays.toString(names2));

//        if (!names[0].startsWith("P")){
//            System.out.println(names[0]);
//        }
//        if (!names[1].startsWith("P")){
//            System.out.println(names[1]);
//        }
//        if (!names[2].startsWith("P")){
//            System.out.println(names[2]);
//        }
//        if (!names[3].startsWith("P")){
//            System.out.println(names[3]);
//        }
//        if (!names[4].startsWith("P")){
//            System.out.println(names[4]);
//        }
    }
}
