package com.company;

public class lecture_10_resultingdatatype {
    public static void main(String[] args) {
//        byte a = 6;
//        int b = 4;
//        short c = 9;
//        int y = a+ b;
//        float z = 6.5f + a;
//        System.out.println(z);

//     increment and decrement operator

        int i = 56;
//        int l = i++; // first l is assigned i (56) then i is incremented

        int j = 45;
       int k = j++; //first j is incremented then c is nassigned j (46)

        System.out.println(i++);
        System.out.println(i);
        System.out.println(++i);
        System.out.println(i);

//        System.out.println(l);
        System.out.println(k);
        int q = 7;
        int w = ++q * 8;
        System.out.println(w);

//        character ka kaise increment hota hai
        char ch = 'B';
        ch++;
        System.out.println(ch);
    }
}
