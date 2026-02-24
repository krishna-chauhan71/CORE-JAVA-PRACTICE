package com.company;
import java.util.Scanner;
public class college_practice_set {
    public static void main(String[] args){

        //PROGRAM NUMBER 01

        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the value to find SI");
//        System.out.print("enter the value of P : ");
//        int p = sc.nextInt();
//        System.out.print("enter the value of R: ");
//        int r = sc.nextInt();
//        System.out.print("enter the value of T : ");
//        int t = sc.nextInt();
//        System.out.print("The SI is : "+ (p*r*t)/100);

        // PROGRAM NUMBER 02

//        System.out.println("To perform arithematic operation" );
//        System.out.println("Enter the value a :");
//        int a = sc.nextInt();
//        System.out.println("Enter the value b :");
//        int b = sc.nextInt();
//        System.out.println("The addition of two numbar is :" + (a+b));
//        System.out.println("The subtraction of two number is :" + (a-b));
//        System.out.println("The multiplication of two number is :" + (a*b));
//        System.out.println("The division of two number is :"+ (a/b));

            //PROGRAM NUMBER 03
        boolean a = true;
        boolean b = false;
        boolean c = true;
        if(a && b && c) { //(AND) //&& ka matlab hota hai ki sabhi condition sahi hona chaiye tabhi true nhi to false milega
            System.out.println("T");
        }
        else{
            System.out.println("N");
        }
        boolean p = true;
        boolean q = false;
        boolean r = false;
        if(p || q || r) {  // (OR)|| logical operator me ek bhi ture hua to true nhi to false
            System.out.println("T");

        }
        else{
            System.out.println("F");
        }
        //logical not ka kaam hota hai true ko false aur false ko true bana ka
        System.out.println("For logical not");
        System.out.print("not(a) is:");
        System.out.println(!a);
        System.out.print("not(b) is:");
        System.out.println(!b);
        System.out.print("not(p) is:");
        System.out.println(!p);


    }


}
