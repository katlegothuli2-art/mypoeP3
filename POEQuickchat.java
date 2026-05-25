/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poequickchat;
import java.util.Scanner;

/**
 *
 * @author katle
 */
public class POEQuickchat {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        //Varianbles
        int sentMessages = 0;
        boolean running = true;
        int choice = 0;
        
        String recipientName;
        String recipientCell;
        String message;
        
        System.out.println("Welcome to QuickChat");
        
        //while loop
       while (running){
           //Menu
           System.out.println("\n===MENU===");
           
            System.out.println("1. Send Message");
            System.out.println("2. Display Messages");
            System.out.println("3. Quit");
            
            System.out.print("Choose option: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            
            //first option
            if (choice == 1){ 
                
                    //Recipient inputs
                    System.out.print("Enter recipient name: ");
                    recipientName = scanner.nextLine();
                   
                    System.out.println("Enter recipient cell: ");
                    recipientCell = scanner.nextLine();
                
                    System.out.print("Enter message: ");
                    message = scanner.nextLine();
                    
                    //Message validating using if else statement
                    if(message.length() <= 250){
                        sentMessages++; //counter loop
                    
                    //Message ID
                    String messageID = "MSG" + sentMessages;
                    
                    //Message hash
                    String messageHash = recipientName.charAt(0) + "" + sentMessages;
                        
                        System.out.println("\nMessage sent successfully!");
                        sentMessages++;
                        
                        //Show message details
                        System.out.println("Message ID: " + messageID);
                        System.out.println("Message Hash: " + messageHash);
                        System.out.println("Recipient Name: " + recipientName);
                        System.out.println("Recipient Cell: " + recipientCell);
                        System.out.println("Message: " + message);
                        
                    }else {
                        int extra = message.length() - 250;
                        
                        System.out.println("Message exceeds 250 characters by " + extra + "characters");
                    }
            }
            //second option using else if statement
            else if (choice ==2){
                System.out.println("Display Messages - Coming Soon.");
            }
            // third otpion using else if
            else if (choice == 3){  
                running = false;            
                System.out.println("Total messages sent: " + sentMessages);
                
                System.out.println("Goodbye!");
            }
            //invalid option
            else{
                System.out.println("Incorrect option.");
            }
       }
       scanner.close();
    }
}
