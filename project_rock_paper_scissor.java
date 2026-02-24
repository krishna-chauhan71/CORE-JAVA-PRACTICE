package com.company;
import java.util.Random;
import java.util.Scanner;
public class project_rock_paper_scissor {
    public static void main(String[] args){
        // 0 for rock
        // 1 for paper
        // 2 for scissor
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 0 for rock, 1 for paper, 2 for scissor ");
        int userinput = sc.nextInt();

        Random random = new Random();
        int computerinput = random.nextInt(3);

        if(userinput == computerinput){
            System.out.println("Draw");

        }
        else if (userinput == 0 && computerinput == 2 || userinput == 1 && computerinput== 0 || userinput == 2 && computerinput == 1)
        {
            System.out.println("User Win!");
        }
        else {
            System.out.println("Computer Win!");
        }
        System.out.println("Computer Choice: " + computerinput);
        if (computerinput==0){
            System.out.println("computer choice: rock");
        }
        else if(computerinput==1){
            System.out.println("computer choice: paper");
        }
        else if(computerinput==2){
            System.out.println("computer choice: scissor");
        }
    }
}
