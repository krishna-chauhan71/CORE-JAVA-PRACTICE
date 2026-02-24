package com.company;
public class kc_17_logical {
    public static void main(String[] args) {
        boolean a = true;
        boolean b = false;
        boolean c = true;
        if(a && b && c) {  //&& ka matlab hota hai ki sabhi condition sahi hona chaiye tabhi true nhi to false milega
            System.out.println("T");
        }
        else{
                System.out.println("N");
            }
        boolean p = true;
        boolean q = false;
        boolean r = false;
        if(p || q || r) {  // || logical operator me ek bhi ture hua to true nhi to false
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

