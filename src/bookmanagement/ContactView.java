package bookmanagement;

import java.util.List;
import java.util.Scanner;

public class ContactView {
    private final Scanner scanner = new Scanner(System.in);

    public Contact createContact() {
        Contact contact = new Contact();
        System.out.println("--- Add New Contact ---");
        System.out.print("Name: ");
        contact.setName(scanner.nextLine());
        System.out.print("Phone: ");
        contact.setPhone(scanner.nextLine());
        System.out.print("Email: ");
        contact.setEmail(scanner.nextLine());
        return contact;
    }

    public void displayContacts(List<Contact> contacts) {
        System.out.println("--- Contact List ---");
        for (Contact contact : contacts) {
            System.out.println("Name : " + contact.getName());
            System.out.println("Phone: " + contact.getPhone());
            System.out.println("Email: " + contact.getEmail());
            System.out.println("--------------------");
        }
    }

    public String getNameForUpdate() {
        System.out.print("Enter the name of the contact to update: ");
        return scanner.nextLine();
    }

    public void updateContactDetails(Contact contact) {
        System.out.println("Updating contact: " + contact.getName());
        System.out.print("New Phone: ");
        contact.setPhone(scanner.nextLine());
        System.out.print("New Email: ");
        contact.setEmail(scanner.nextLine());
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}