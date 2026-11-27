package ru.netology.lessons.lesson8;

import java.util.Arrays;

public class Lesson81 {
    public static void main(String[] args) {
        int[] arr = new int[5];

        int[][] arr2 = {
                {1},
                {22, 222},
                {987, 298, 989}
        };

//        int[][] arr2 = {
//                new int[1], // или { 1 }
//                new int[4], //  {22, 222}
//                new int[2] //  {22, 222}
//        };
//        int[][] arr2 = new int[3][5];
//        arr2[0] = new int[1];
//        arr2[1] = new int[4];
//        arr2[2] = new int[2];

        for (int i = 0; i < arr2.length; i++){
//            int[] tmp = arr2[i];
            for (int j = 0; j < arr2[i].length; j++){
                System.out.print(arr2[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("ты пупсик!");
//        arr2[1][3] = 15;
//
//        System.out.println(Arrays.deepToString(arr2));

    }
}
