package com.company;
public class practiceset06 {
    public static void main(String[] args) {
//        practice set 1
//        float[] arr = {23.4f, 24.6f, 76.5f, 5.7f};
//        float sum = 0;
//        for (float element : arr) {
//            sum = sum + element;
//            System.out.println("the value of sum is : "+sum);
//        }
//        practice 2
//        float[] arr = {23.4f, 24.6f, 76.5f, 5.7f};
//        float num = 23.4f;
//        boolean isInArrray = false;
//        for (float element : arr) {
//           if (num==element) {
//               isInArrray = true;
//               break;
//           }
//        }
//        if(isInArrray){
//            System.out.println("the value is present in arr : ");
//        }
//        else {
//            System.out.println("the value is not present in array : ");
//        }
//        practic set 3
//        float[] arr = {23.4f, 24.6f, 76.5f, 5.7f};
//        float sum = 0;
//        for (float element : arr) {
//            sum = sum + element;
//        }
//            System.out.println("the value of avg sum is : " + sum / arr.length);
//        pactic set 4
        int[][] mat1 = {{1, 2, 3},
                {4, 5, 6}};
        int[][] mat2 = {{2, 4, 7},
                {4, 7, 8}};
        int[][] result = {{0, 0, 0},
                {0, 0, 0}};
        for (int i = 0; i < mat1.length; i++) {
            for (int j = 0; i < mat1[i].length; j++) {
                System.out.format("the setting value for i = %d and j = %d\n", i, j);
                result[i][j] = mat1[i][j] + mat2[i][j];
            }
        }
        for (int i = 0; i < mat1.length; i++) {
            for (int j = 0; i < mat1[i].length; j++) {
                System.out.print(result[i][j] + " ");
                result[i][j] = mat1[i][j] + mat2[i][j];
            }
        }
        System.out.println("");
    }
}

