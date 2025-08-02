package bookmanagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContactController controller = new ContactController();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Address Book Menu ---");
            System.out.println("1. Add Contact");
            System.out.println("2. Display Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = 0;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> controller.addContact();
                case 2 -> controller.displayContacts();
                case 3 -> controller.updateContact();
                case 4 -> {
                    running = false;
                    System.out.println("Exiting Address Book. Goodbye!");
                }
                default -> System.out.println("Please enter a valid choice (1-4).");
            }
        }

        scanner.close();
    }
}