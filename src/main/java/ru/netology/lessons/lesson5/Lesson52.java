package ru.netology.lessons.lesson5;

public class Lesson52 {
    public static void main(String[] args) {
        task1();
        task2();
    }

    public static void task1() {
        String s = " ";
        s = s + "Hello";
        s = s + " ";
        s = s + "world";
        System.out.println(s);

        StringBuilder sb = new StringBuilder();
        sb.append("Hello");
        sb.append(" ");
        sb.append("world");
        String ss = sb.toString();
        System.out.println(ss);
    }

        public static void task2() {
            final  int N =  1000000;

            System.out.println("Start!");
//            String s = " ";
            StringBuilder sb = new StringBuilder();
            for(int i = 0;  i < N; i++){
                if (i %(N/100) == 0) System.out.println((i/(N/100)) + "%...");
//                s = s + '!';
                sb.append('!');
            }
            String s = sb.toString();
            System.out.println("Finish");
            System.out.println("Generated string with " + s.length() + " length");
        }
    }
