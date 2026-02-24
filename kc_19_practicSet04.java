package com.company;
import java.util.Scanner;
public class kc_19_practicSet04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //question 01
//        int a = 10;
//        if(a==11) {
//            System.out.println("i am 11");
//        }
//        else {
//            System.out.println("i am not 11");
//        }

        //second practice question
        byte m1, m2, m3;
        System.out.println("Enter the number of first subject");
         m1 = sc.nextByte();
        System.out.println("Enter the number of second subject");
         m2 = sc.nextByte();
        System.out.println("Enter the number of third subject");
         m3 = sc.nextByte();
        float avg =(m1 + m2 + m3)/3.0f;
        System.out.println("your overall percentage is :" +avg);
        if(avg>=40 && m1>=33 && m2>=33 && m3>=33) {
            System.out.println("pass");
        }
        else{
            System.out.println("fail");
        }

    }
}
