package loginsystem001;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
import loginsystem001.Login;
import java.util.Scanner;

public class Main {

    // PART 3: Parallel arrays to hold all message data statically across menus
    private static String[] recipientsArray = new String[100];
    private static String[] messagesArray = new String[100];
    private static String[] statusFlagsArray = new String[100];
    private static String[] messageIDsArray = new String[100];
    private static String[] messageHashesArray = new String[100];
    private static int totalLoggedRecords = 0; // Tracks data entry count

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Login login = new Login();

        // Pre-populating the required assignment assignment test data instantly
        populateAssignmentData();

        System.out.println("=== Registration ===");

        System.out.print("Enter first name: ");
        String firstName = input.nextLine();

        System.out.print("Enter last name: ");
        String lastName = input.nextLine();

        System.out.print("Enter username (Max 5 characters and must include _ ): ");
        String username = input.nextLine();

        System.out.print("Enter password (Min 8 chars with capital, number & special char.): ");
        String password = input.nextLine();

        System.out.print("Enter SA cell number (Must Begin With +27...): ");
        String cell = input.nextLine();

        String result = login.registerUser(username, password, cell);
        System.out.println(result);

        if (result.equals("Your Registration was successful.")) {

            System.out.println("\n=== Login ===");

            System.out.print("Enter username: ");
            String user = input.nextLine();

            System.out.print("Enter password : ");
            String pass = input.nextLine();

            boolean success = login.loginUser(user, pass);

            String message = login.returnLoginStatus(success, firstName, lastName);
            System.out.println(message);

            // PART 2 STARTS HERE
            if (success) {

                System.out.println("\nWelcome to QuickChat.");

                System.out.print("How many messages would you like to send? ");
                int numMessages = input.nextInt();
                input.nextLine();

                int choice = 0;
                int totalSent = 0;

                while (choice != 3) {

                    System.out.println("\n===== MENU =====");
                    System.out.println("1) Send Messages");
                    System.out.println("2) Show Task Reports (Search/Delete/Longest)");
                    System.out.println("3) Quit");

                    System.out.print("Choose option: ");
                    choice = input.nextInt();
                    input.nextLine();

                    switch (choice) {

                        case 1:
                            if (totalSent >= numMessages) {
                                System.out.println("\nMessage limit reached.");
                                break; 
                            }

                            for (int i = totalSent; i < numMessages; i++) {

                                Message msg = new Message();

                                System.out.print("Enter recipient number (Should Start With +27): ");
                                String recipient = input.nextLine();

                                System.out.println(msg.checkRecipientCell(recipient));

                                System.out.print("Enter your message (Should Not Exceed 250 Character): ");
                                String text = input.nextLine();

                                System.out.println(msg.checkMessage(text));

                                msg.setMessageDetails(recipient, text, i);

                                System.out.println("\n1) Send Message");
                                System.out.println("2) Disregard Message");
                                System.out.println("3) Store Message");

                                System.out.print("Choose option: ");
                                int sendOption = input.nextInt();
                                input.nextLine();

                                String sendResult = msg.sentMessage(sendOption);
                                System.out.println(sendResult);

                                if (sendOption == 1 || sendOption == 2 || sendOption == 3) {
                                    totalSent++;
                                    
                                    // PART 3 integration: Capture details and write to parallel storage arrays
                                    String flag = (sendOption == 1) ? "Sent" : (sendOption == 2) ? "Disregard" : "Stored";
                                    saveMessageToArrays(recipient, text, flag, "MSG_" + (totalLoggedRecords + 1), "HASH_" + (totalLoggedRecords + 1));
                                }

                                System.out.println("\n===== MESSAGE DETAILS =====");
                                System.out.println(msg.printMessages());
                            }

                            System.out.println("\nTotal messages sent: " + totalSent);
                            break;

                        case 2:
                            // PART 3 STARTS HERE: Complete Task Report Sub-menu
                            manageTaskReportMenu(input);
                            break;

                        case 3:
                            System.out.println("Goodbye.");
                            break;

                        default:
                            System.out.println("Invalid option.");
                    }
                }
            }
        }

        input.close();
    }

    // Helper method to add items into the parallel arrays cleanly
    private static void saveMessageToArrays(String recipient, String text, String flag, String id, String hash) {
        if (totalLoggedRecords < 100) {
            recipientsArray[totalLoggedRecords] = recipient;
            messagesArray[totalLoggedRecords] = text;
            statusFlagsArray[totalLoggedRecords] = flag;
            messageIDsArray[totalLoggedRecords] = id;
            messageHashesArray[totalLoggedRecords] = hash;
            totalLoggedRecords++;
        }
    }

    // Hardcoded Assignment Core Test Data Loader
    private static void populateAssignmentData() {
        saveMessageToArrays("+27834557896", "Did you get the cake?", "Sent", "MSG_01", "HASH_01");
        saveMessageToArrays("+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored", "0838884567", "HASH_02");
        saveMessageToArrays("+27834484567", "Yohoooo, I am at your gate.", "Disregard", "MSG_03", "HASH_03");
        saveMessageToArrays("0838884567", "It is dinner time !", "Sent", "0838884567", "HASH_04");
        saveMessageToArrays("+27838884567", "Ok, I am leaving without you.", "Stored", "MSG_05", "HASH_05");
    }

    // Part 3 Operations Sub-Menu System
    private static void manageTaskReportMenu(Scanner input) {
        boolean back = false;
        while (!back) {
            System.out.println("\n---- TASK REPORT DATA ENGINE ----");
            System.out.println("1) Display Senders & Recipients");
            System.out.println("2) Display Longest Stored Message");
            System.out.println("3) Search for Message by ID");
            System.out.println("4) Search All Messages for a Recipient");
            System.out.println("5) Delete Message by Hash Key");
            System.out.println("6) Print Full Status Report");
            System.out.println("7) Back to Main Menu");
            System.out.print("Select action: ");

            String choice = input.nextLine();
            switch (choice) {
                case "1":
                    System.out.println("\n--- Senders and Recipients ---");
                    for (int i = 0; i < totalLoggedRecords; i++) {
                        if (messagesArray[i] != null) {
                            System.out.println("ID/Sender: " + messageIDsArray[i] + " -> Recipient: " + recipientsArray[i]);
                        }
                    }
                    break;
                case "2":
                    String longest = "";
                    for (int i = 0; i < totalLoggedRecords; i++) {
                        if (messagesArray[i] != null && messagesArray[i].length() > longest.length()) {
                            longest = messagesArray[i];
                        }
                    }
                    System.out.println("\nLongest Message Found: \"" + longest + "\"");
                    break;
                case "3":
                    System.out.print("Enter Message ID to search: ");
                    String searchId = input.nextLine();
                    boolean idFound = false;
                    for (int i = 0; i < totalLoggedRecords; i++) {
                        if (messageIDsArray[i] != null && messageIDsArray[i].equalsIgnoreCase(searchId)) {
                            System.out.println("\nRecipient: " + recipientsArray[i] + "\nMessage: \"" + messagesArray[i] + "\"");
                            idFound = true;
                            break;
                        }
                    }
                    if (!idFound) System.out.println("Message ID not tracked.");
                    break;
                case "4":
                    System.out.print("Enter Recipient cell number: ");
                    String searchRecipient = input.nextLine();
                    boolean recFound = false;
                    System.out.println("\n--- Found Records ---");
                    for (int i = 0; i < totalLoggedRecords; i++) {
                        if (recipientsArray[i] != null && recipientsArray[i].equals(searchRecipient)) {
                            System.out.println("-> " + messagesArray[i] + " [" + statusFlagsArray[i] + "]");
                            recFound = true;
                        }
                    }
                    if (!recFound) System.out.println("No records found for that recipient.");
                    break;
                case "5":
                    System.out.print("Enter Message Unique Hash key to delete: ");
                    String targetHash = input.nextLine();
                    boolean deleted = false;
                    for (int i = 0; i < totalLoggedRecords; i++) {
                        if (messageHashesArray[i] != null && messageHashesArray[i].equalsIgnoreCase(targetHash)) {
                            System.out.println("\nDeleted: \"" + messagesArray[i] + "\" successfully extracted.");
                            recipientsArray[i] = null;
                            messagesArray[i] = null;
                            statusFlagsArray[i] = null;
                            messageIDsArray[i] = null;
                            messageHashesArray[i] = null;
                            deleted = true;
                            break;
                        }
                    }
                    if (!deleted) System.out.println("Hash string lookup failed.");
                    break;
                case "6":
                    System.out.println("\n================ FULL TASK ARCHIVE REPORT ================");
                    for (int i = 0; i < totalLoggedRecords; i++) {
                        if (messagesArray[i] != null) {
                            System.out.println("Hash: " + messageHashesArray[i] + " | Recipient: " + recipientsArray[i]);
                            System.out.println("ID: " + messageIDsArray[i] + " | Status: " + statusFlagsArray[i]);
                            System.out.println("Content: \"" + messagesArray[i] + "\"");
                            System.out.println("----------------------------------------------------------");
                        }
                    }
                    break;
                case "7":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid selection.");
            }
        }
    }
}