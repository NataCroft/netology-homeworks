package ru.netology.homeworks.lesson6Netology;

public class BookClass {

        public static void main(String[] args) {
            Book book1 = new Book("Война и мир", 1869, "Лев Толстой", 1225);
            Book book2 = new Book("Старик и море", 1952, "Эрнест Хемингуэй", 128);

            System.out.println(book1.isBig());
            System.out.println(book2.isBig());

            System.out.println(book1.matches("Толстой"));
            System.out.println(book1.matches("Пушкин"));
            System.out.println(book2.matches("море"));

            System.out.println(book1.estimatePrice());
            System.out.println(book2.estimatePrice());

            Book tiny = new Book("Брошюра", 2020, "Автор", 50);
            System.out.println(tiny.estimatePrice());
        }
    }

