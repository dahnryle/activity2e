/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

import java.util.Scanner;

/**
 *
 * @author CL2~PC03
 */
public class newJavaFile {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        Scanner input = new Scanner (System.in);
        System.out.println("Hello World!");
        System.out.println("newJavaFile");
        
        System.out.println("[1] - Rock");
        System.out.println("[2] - Paper");
        System.out.println("[3] - Scissor");
        
        System.out.print("Enter player 1:");
        int p1 = input.nextInt();
        System.out.print("Enter player 2:");
        int p2 = input.nextInt();
        
        if (p1==1 && p2==1)
        {
        System.out.print("Draw");
        
    }
    else if ((p1 == 1 && p2 == 3) ||
             (p1 == 2 && p2 == 1) ||
             (p1 == 3 && p2 == 2)) {
        System.out.print("player 1 wins");
     
    }
else {
        System.out.print("player 2 wins!");
    }
        // TODO code application logic here
    }
}
