/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.addnumbers;

/**
 *
 * @author Student
 */
import java.util.Scanner;

public class AddNumbers {
    
    public static void main(String[] args) {
         System.out.println("Welcome to   Programming");   
      // Declare 
      int number1;
      int number2 ;
      int sum;
            
        Scanner input = new Scanner(System.in); 
        // Ask user for two numbers
       System.out.println("Enter the first number: ") ;
       number1= input.nextInt();
        
       System.out.println("Enter the second number: ") ;
       number2 = input.nextInt();
        // addition of sum
       sum = number1+ number2;
        // Display result
       System.out.println("The sum is: "+ sum);
    }
}