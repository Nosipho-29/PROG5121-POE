/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication2;

import java.util.ArrayList;
import java.util.Random;
import javax.swing.JOptionPane;

/**
 *
 * @author RC_Student_Lab
 */
class Chat {
     String firstName;
     String lastName;
     String registeredUsername;
     String registeredPassword;
     String loginUserName;
     String loginPassword;
     String messageNumber;
     
    ArrayList<String> disregardMessage = new ArrayList<>();
    ArrayList<String> storeMessage = new ArrayList<>();
    ArrayList<String> sentMessage = new ArrayList<>();
    ArrayList<String> recipientPhone = new ArrayList<>();
    ArrayList<String> hashID = new ArrayList<>();
    ArrayList<String> uniqueMessageID = new ArrayList<>();
    
    Random random = new Random();
    

     public boolean checkUserName(String username) {
         return username.contains("_") && username.length() <= 5;
     }
     
     public boolean checkPasswordComplexity(String password) {
      return password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[!@#$%^&*_+=-])(?=\\S+$).{8,}$");
     }
     
     public static boolean checkCellPhone(String phoneNumber) {
         return (phoneNumber.matches("^\\+27[6-8][0-9]{8}$") && (phoneNumber.startsWith("+27") || phoneNumber.length() <= 10));
     }
         
    // Check message ID length
    public boolean checkMessageIdLength(String messageId) {
        return messageId.length() <= 10;
    }

    // Check recipient cell length
    public int checkRecipientCellLength(String cellphone) {
        return cellphone.length();
         
     }
    
    ///////REGISTRATION/////////
     
     public String registerUser() {    
         String userName;
         String userPassword;
         String userPhoneNumber;
        
         
     // user registration process
     
      firstName = JOptionPane.showInputDialog(null, "Please enter your first name:" , "Registration" ,JOptionPane.PLAIN_MESSAGE);
      lastName = JOptionPane.showInputDialog(null, "Please enter your last name:", "Registration", JOptionPane.PLAIN_MESSAGE);
   
        //loops
       do {
            userName = JOptionPane.showInputDialog(null, "Please enter your username (≤5 chars and must contain an underscore):", "Registration", JOptionPane.PLAIN_MESSAGE);
            if (userName == null) return "Registration cancelled";
            if (!checkUserName(userName)) {
                JOptionPane.showMessageDialog(null, "Invalid username. It must contain an underscore and be ≤5 characters.", "Error", JOptionPane.PLAIN_MESSAGE);
            } else {
                break;
            }
        } while (true);

        // Password loop
        do {
            userPassword = JOptionPane.showInputDialog(null, "Please enter your password (min 8 characters; uppercase/lowercase/number/special):","Registration", JOptionPane.PLAIN_MESSAGE);
            if (userPassword == null) return "Registration cancelled";
            if (!checkPasswordComplexity(userPassword)) {
                JOptionPane.showMessageDialog(null, "Invalid password. Ensure it meets the complexity rules.","Error", JOptionPane.PLAIN_MESSAGE);
            } else {
                break;
            }
        } while (true);

        // Phone number loop (optional, not used in login logic)
        do {
            userPhoneNumber = JOptionPane.showInputDialog(null, "Please enter your phone number (South African with +27):","Registration" ,JOptionPane.PLAIN_MESSAGE);
            if (userPhoneNumber == null) {
                // allow skipping phone number, but ask again (or accept cancellation)
                int confirm = JOptionPane.showConfirmDialog(null, "No phone entered. Do you want to cancel registration?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) return "Registration cancelled";
            } else if (!checkCellPhone(userPhoneNumber)) {
                JOptionPane.showMessageDialog(null, "Invalid phone format. Use +27XXXXXXXXX.","Error", JOptionPane.PLAIN_MESSAGE);
            } else {
                break;
            }
        } while (true);

        registeredUsername = userName;
        registeredPassword = userPassword;

        JOptionPane.showMessageDialog(null, "Registration complete for " + registeredUsername + ".");
        return "Registration successful";
    } 
       
          
   public boolean loginUser() {
    loginUserName = JOptionPane.showInputDialog(null,
            "Enter your username:",
            "Login",
            JOptionPane.PLAIN_MESSAGE);

    if (loginUserName == null) return false;

    loginPassword = JOptionPane.showInputDialog(null,
            "Enter your password:",
            "Login",
            JOptionPane.PLAIN_MESSAGE);

    if (loginPassword == null) return false;

    if (loginUserName.equals(registeredUsername) &&
        loginPassword.equals(registeredPassword)) {

        JOptionPane.showMessageDialog(null,
                "Welcome " + firstName + " " + lastName);

        //  Show the QuickChat menu immediately after login
        showMainMenu();
        
        return true;   // ✔ ALLOW program to continue
    }

    JOptionPane.showMessageDialog(null, "Incorrect login.");
    return false;
}
        


      
    public String returnLoginStatus() {
         if (loginUser()) {
         JOptionPane.showMessageDialog(null,"Login successful!" );
     }else {
     JOptionPane.showMessageDialog(null,"Login unsuccessful, username or password is incorrect");
      }
        return null;
     } 

    public void sendMessage() {

     messageNumber = JOptionPane.showInputDialog(null, 
            "How many messages do you want to send?", 
            "Message count input", 
            JOptionPane.PLAIN_MESSAGE);

    if (messageNumber == null) return;

    try {

        int messageCount = Integer.parseInt(messageNumber);

        for (int i = 1; i <= messageCount; i++) {

            // ENTER RECIPIENT INSIDE LOOP — REQUIRED
            String recipientNumber;
            do {
                recipientNumber = JOptionPane.showInputDialog(null,
                        "Enter recipient number for message " + i,
                        "Recipient Number Input",
                        JOptionPane.PLAIN_MESSAGE);

                if (recipientNumber == null) return;

                if (!checkCellPhone(recipientNumber)) {
                    JOptionPane.showMessageDialog(null,
                            "Invalid! Must be +27 and 12 digits.");
                }

            } while (!checkCellPhone(recipientNumber));

            // ENTER MESSAGE
            String messageContent;
            do {
                messageContent = JOptionPane.showInputDialog(null,
                        "Enter message " + i + " (max 250 chars):",
                        "Message Input",
                        JOptionPane.PLAIN_MESSAGE);

                if (messageContent == null) return;

                if (messageContent.length() > 250) {
                    JOptionPane.showMessageDialog(null,
                            "Please enter a message of less than 250 characters.");
                }

            } while (messageContent.length() > 250);

            // Create ID + HASH (fixed)
            String id = checkMessageId();
            String hash = createMessageHash(id, messageContent, i);

            // Ask user: send/store/discard
            String[] options = {"Send Message", "Store Message", "Disregard Message"};
            int action = JOptionPane.showOptionDialog(null,
                    "Choose action:",
                    "Message Action",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[0]);

            switch (action) {

                case 0 -> {
                    sentMessage.add(messageContent);
                    uniqueMessageID.add(id);
                    recipientPhone.add(recipientNumber);
                    hashID.add(hash);

                    JOptionPane.showMessageDialog(null,
                            "Message sent!\nMessage ID: " + id + "\nHash: " + hash);
                }

                case 1 -> {
                    storeMessage.add(messageContent);
                    JOptionPane.showMessageDialog(null, "Message Stored.");
                }

                case 2 -> {
                    disregardMessage.add(messageContent);
                    JOptionPane.showMessageDialog(null, "Message Disregarded.");
                }
            }
        }

        printMessages();
        JOptionPane.showMessageDialog(null,
                "Total messages sent: " + returnTotalMessages());

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null,
                "Invalid number. Please enter digits only.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}

   
          
    // Generate message ID
    public String checkMessageId() {
         return String.format("%010d", random.nextInt(1_000_000_000));

    }
    
   public String createMessageHash(String messageId, String messageContent, int i) {

    String msg = messageContent.trim().toUpperCase();
    String[] words = msg.split("\\s+");

    String firstWord = words[0];
    String lastWord = words.length > 1 ? words[words.length - 1] : words[0];

    String merged = firstWord + lastWord;

    String firstTwo = messageId.substring(0, 2);

    return firstTwo + ":" + messageNumber + ":" + merged;
}



    // Count total sent messages
    public int returnTotalMessages() {
        return sentMessage.size();
    }

    // Print messages
    public void printMessages() {
        if (sentMessage.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No message was sent.");
            return;
        }
        
        StringBuilder display = new StringBuilder("SENT MESSAGES\n");
        for (int i = 0; i < sentMessage.size(); i++) {
            display.append("\nMessage ").append(i + 1).append(":\n")
                   .append("\tMessage ID: ").append(uniqueMessageID.get(i)).append("\n")
                   .append("\tHash: ").append(hashID.get(i)).append("\n")
                   .append("\tRecipient: ").append(recipientPhone.get(i)).append("\n")
                   .append("\tContent: ").append(sentMessage.get(i)).append("\n");
        }

        JOptionPane.showMessageDialog(null, display.toString());
    }
    
    
    
    //Part 3 
    public void messageManagement(){
          String[] options = {
            "Search by Message ID",
            "Search Recipient Messages",
            "Display Longest Sent Message",
            "Delete by Hash",
            "Display Report",
            "Back to Main Menu"
    };

    int action = JOptionPane.showOptionDialog(
            null,
            "Select an option",
            "Message Management",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.PLAIN_MESSAGE,
            null,
            options,
            options[0]
    );

    switch (action) {
        case 0 -> searchById_GUI();
        case 1 -> searchRecipient_GUI();
        case 2 -> displayLongestMessage_GUI();
        case 3 -> deleteByHash_GUI();
        case 4 -> displayReport_GUI();
        case 5 -> showMainMenu();
    }
}
    
    public String searchById(String id) {
    int index = uniqueMessageID.indexOf(id);

    if (index == -1) {
        return "Message ID not found.";
    }

    return  """
            Message Details:
            Message ID: """ + uniqueMessageID.get(index) + "\n"
            + "Hash: " + hashID.get(index) + "\n"
            + "Recipient: " + recipientPhone.get(index) + "\n"
            + "Message: " + sentMessage.get(index);
}

public void searchById_GUI() {
    String id = JOptionPane.showInputDialog("Enter Message ID:");
    if (id == null) return;
    JOptionPane.showMessageDialog(null, searchById(id));
}

    public String searchRecipient(String number) {

    StringBuilder result = new StringBuilder("Messages for " + number + ":\n\n");

    boolean found = false;
    for (int i = 0; i < recipientPhone.size(); i++) {
        if (recipientPhone.get(i).equals(number)) {
            found = true;
            result.append("- ")
                    .append(sentMessage.get(i))
                    .append("\n");
        }
    }

    if (!found) {
        return "No messages found for recipient " + number;
    }

    return result.toString();
}

public void searchRecipient_GUI() {
    String number = JOptionPane.showInputDialog("Enter recipient number:");
    if (number == null) return;
    JOptionPane.showMessageDialog(null, searchRecipient(number));
}

    public String getLongestMessage() {

    if (sentMessage.isEmpty()) return "No sent messages.";

    String longest = sentMessage.get(0);

    for (String msg : sentMessage) {
        if (msg.length() > longest.length()) {
            longest = msg;
        }
    }

    return longest;
}

public void displayLongestMessage_GUI() {
    JOptionPane.showMessageDialog(null,
            "Longest Message:\n\n" + getLongestMessage());
}

  public String deleteByHash(String hash) {

    int index = hashID.indexOf(hash);

    if (index == -1) {
        return "No message exists with this hash!";
    }

    // Move deleted message to disregarded list
    disregardMessage.add(sentMessage.get(index));

    sentMessage.remove(index);
    recipientPhone.remove(index);
    uniqueMessageID.remove(index);
    hashID.remove(index);

    return "Message successfully deleted.";
}

public void deleteByHash_GUI() {
    String hash = JOptionPane.showInputDialog("Enter Hash:");
    if (hash == null) return;
    JOptionPane.showMessageDialog(null, deleteByHash(hash));
}
 
 public String generateReport() {

    if (sentMessage.isEmpty()) return "No sent messages.";

    StringBuilder report = new StringBuilder("----- SENT MESSAGE REPORT -----\n");

    for (int i = 0; i < sentMessage.size(); i++) {
        report.append("Message ").append(i + 1).append("\n")
                .append("Hash: ").append(hashID.get(i)).append("\n")
                .append("Recipient: ").append(recipientPhone.get(i)).append("\n")
                .append("Message: ").append(sentMessage.get(i)).append("\n\n");
    }

    return report.toString();
}

public void displayReport_GUI() {
    JOptionPane.showMessageDialog(null, generateReport());
}

 public void showMainMenu() {
        String[] options = {"Send Message", "Message Management", "Print Sent Messages", "Exit"};
         {
            int choice = JOptionPane.showOptionDialog(null,
                    "Welcome to QuickChat! Choose an option:",
                    "QuickChat Main Menu",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[0]);

            if (choice == -1 || choice == 3) { // user closed dialog or clicked Exit
                JOptionPane.showMessageDialog(null, "Goodbye!");
                return;
            }

            switch (choice) {
                case 0 -> sendMessage();
                case 1 -> messageManagement();
                case 2 -> printMessages();
           
            }
        }
 }
}

   
    

            

    
    


         
 
 

