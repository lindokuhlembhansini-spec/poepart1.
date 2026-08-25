/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poepart1;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class POEpart1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Registration register = new Registration();
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Please enter the username: ");
        String name = scan.nextLine();
        
        System.out.println("Enter password");
        String password = scan.nextLine();
        
        System.out.println("Enter cellphone number");
        String cellphone = scan.nextLine();
        
        System.out.println(register.registerUser(name, password, cellphone));
        
        
        if(!register.registorStatus(name, password, cellphone)){
            return;
        }
        
        System.out.println("\n===== Register =====");
        
    }
    
   }
