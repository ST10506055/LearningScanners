/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package learningscanners;

import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class LearningScanners {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
       Scanner scName = new Scanner (System.in) ;
       Scanner scLastName = new Scanner (System.in);
       Scanner scAge = new Scanner (System.in);
       
        
      String firstName;
      String lastName;
      int age;
      
        System.out.println("Please enter your first name.");
        firstName = scName.next();
        System.out.println("Please enter your last name.");
        lastName = scLastName.next();
        System.out.println("Please enter your age.");
        age = scAge.nextInt();
        
        System.out.println("\nThank you!");
        System.out.println("\n----------------------------\n");
        System.out.println("Your details are as follows: \n"  + "First Name: " + firstName + "\nLast Name: " + lastName + "\nAge: " + age);
        
        
      
        
        
    }
    
}
