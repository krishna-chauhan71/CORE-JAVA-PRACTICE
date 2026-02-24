package com.company;
import java.util.Scanner;
public class percentageCalculate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m1,m2,m3,m4,m5;
        int total;
        double percentage;

        System.out.println("Enter the number of 1st subject ");
        m1 = sc.nextInt();

        System.out.println("Enter the number of 2nd subject ");
        m2 = sc.nextInt();

        System.out.println("Enter the number of 3rd subject ");
        m3 = sc.nextInt();

        System.out.println("Enter the number of 4th subject ");
        m4 = sc.nextInt();

        System.out.println("Enter the number of 5th subject ");
        m5 = sc.nextInt();

        total = m1 + m2 + m3 + m4 + m5;

        percentage = (total / 500.0) * 100;

        System.out.println("Total marks: "+total);

        System.out.println("Total percentage: "+percentage);



    }
}
