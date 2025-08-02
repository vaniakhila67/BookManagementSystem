package bookmanagement;

import java.util.ArrayList;
import java.util.List;

public class ContactController {
    private final List<Contact> contacts;
    private final ContactView view;

    public ContactController() {
        contacts = new ArrayList<>();
        view = new ContactView();
    }

    public void addContact() {
        Contact contact = view.createContact();
        contacts.add(contact);
        view.showMessage("Contact added successfully!");
    }

    public void displayContacts() {
        view.displayContacts(contacts);
    }

    public void updateContact() {
        String nameToUpdate = view.getNameForUpdate();
        for (Contact contact : contacts) {
            if (contact.getName().equalsIgnoreCase(nameToUpdate)) {
                view.updateContactDetails(contact);
                view.showMessage("Contact updated successfully!");
                return;
            }
        }
        view.showMessage("Contact not found.");
    }
}