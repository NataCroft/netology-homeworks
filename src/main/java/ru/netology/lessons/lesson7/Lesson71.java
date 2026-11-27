package ru.netology.lessons.lesson7;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Lesson71 {
    public static void main(String[] args) {
       int x;
        int[] arr = new int[5];
        arr [0] = 5;
        arr [1] = 3;
        arr [2] = 15;
        arr [3] = 100;
        arr [4] = 1;
        System.out.println(arr[0]);
        System.out.println(arr[4]);
        System.out.println(Arrays.toString(arr));

        int[] arr2  = {5, 3, 15, 100, 1};
//        System.out.println(arr == arr2);
//        System.out.println(arr.equals(arr2));
        System.out.println(Arrays.equals(arr, arr2));
    }
}
