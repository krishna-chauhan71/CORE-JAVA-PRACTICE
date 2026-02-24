package com.company;
 import java.util.Scanner;
public class ch_2_practicset {
     public static void main(String[] args) {

//         practice set 01
         float a = 7/4 * 9/2;
         float b = 7/4.0f * 9/2.0f;
         System.out.println(a);
         System.out.println(b);

//         practice set 02
//         encrypting the data
         char grade = 'B';
         grade =(char)(grade + 8);
         System.out.println(grade);

//         decrypting the grade
        grade =(char) (grade - 8);
         System.out.println(grade);

//         practice set 03
         Scanner sc= new Scanner(System.in);
         int x = sc.nextInt();
         System.out.println(x>10);

//      practice 04
         int v = 12;
         int u = 9;
         int p = 5;
         int s =8;
         float calu = (v*v - u*u)/2*a*s;
         System.out.println(calu);

//         practic set 05
         int l = 7;
         int o = 7*49/7 + 35/7;
         System.out.println(o);

    }
}
