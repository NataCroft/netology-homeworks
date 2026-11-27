package ru.netology.lessons.lesson6;

public class Lesson61 {
    public static void main(String[] args) {

        System.out.println("Max rating, " + Singer.maxRating);

        Singer singer = new Singer("Pete", 8);
//        singer.name = "Pete";
//        singer.age = 8;
//        singer.rating = 3;
        singer.sing("Good morning");
//        System.out.println(singer.isTooYoung());
        System.out.println(singer);
        System.out.println("Max rating, " + Singer.maxRating);

Singer singer2 = new Singer("Anya", 15, 4);
        System.out.println(singer2);
        System.out.println("Max rating, " + Singer.maxRating);

        Album album = new Album("Hal", 2021, singer2);
    }
}
