/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */


import java.util.Scanner;


/** *
 * @author CL3-PC01
 */
public class Mavenproject1 {
 
    
    
     public static void main(String[] args) {
         
         Scanner scanner = new Scanner(System.in);
         
        System.out.println("Hello World!");
        
        String username = "name";
        String password = "pass";
        
     
        System.out.print("Enter name : ");
        username = scanner.nextLine();
        
        System.out.print("Enter password : ");
        password = scanner.nextLine();
        
        if (username.equals(username)&& password.equals(password)){
        System.out.println("Login Successful!" + username);
        }
        else{
                System.out.println("Invalid Username and Password");
            }
        
      
        
    }
}
