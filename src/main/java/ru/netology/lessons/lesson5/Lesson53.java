package ru.netology.lessons.lesson5;

public class Lesson53 {

    public static void main(String[] args) {
        WeekDays day = WeekDays.SAT;
        System.out.println(isDayOff(day));
    }
    public static boolean isDayOff (WeekDays day){
        if (day == WeekDays.SAT || day == WeekDays.SUN){
            return true;
        } else {
            return  false;
        }
    }
}
