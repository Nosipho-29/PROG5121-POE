/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication2;

import javax.swing.JOptionPane;

/**
 *
 * @author RC_Student_Lab
 */
public class MainApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     

    Chat input = new Chat();

    // 1. Register user
    input.registerUser();

     boolean loggedIn = input.loginUser();
     if (!loggedIn) {
            JOptionPane.showMessageDialog(null, "Login failed. Exiting.");
        }
     
    // 3. Status message (optional)
    input.returnLoginStatus();

    // 4. Send messages (handles ID + HASH inside)
    input.sendMessage();

    // 5. Show total sent
    System.out.println("Total messages sent: " + input.returnTotalMessages());

    // 6. GUI: Display all sent messages
    input.printMessages();

    // 7. Go to Part 3 management system
    input.messageManagement();

    System.exit(0); // Clean exit
    }
}

         
    

