package view;

import model.ContactModel;
import java.util.*;

public class ContactView {
    private Scanner sc = new Scanner(System.in);

    public int showMenuAndGetChoice() {
        System.out.println("\n--- Address Book Menu ---");
        System.out.println("1. Add Contact");
        System.out.println("2. View All Contacts");
        System.out.println("3. Search Contact");
        System.out.println("4. Update Contact");
        System.out.println("5. Delete Contact");
        System.out.println("6. Sort Contacts");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
        return sc.nextInt();
    }

    public ContactModel getContactInput() {
        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Phone: ");
        String phone = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Address: ");
        String address = sc.nextLine();
        return new ContactModel(name, phone, email, address);
    }

    public String getSearchInput(String type) {
        sc.nextLine();
        System.out.print("Enter " + type + " to search: ");
        return sc.nextLine();
    }

    public void showContact(ContactModel contact) {
        if (contact != null)
            System.out.println(contact);
        else
            System.out.println("Contact not found.");
    }

    public void showAll(List<ContactModel> contacts) {
        if (contacts.isEmpty())
            System.out.println("No contacts.");
        else
            contacts.forEach(System.out::println);
    }

    public int getSortChoice() {
        System.out.println("Sort by: 1. Name  2. Phone  3. Email");
        return sc.nextInt();
    }
}
