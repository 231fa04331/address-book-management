package controller;

import model.*;
import view.*;

import java.util.*;

public class ContactController {
    private ContactDatabase db;
    private ContactView view;

    public ContactController(ContactDatabase db, ContactView view) {
        this.db = db;
        this.view = view;
    }

    public void start() {
        boolean running = true;
        while (running) {
            int choice = view.showMenuAndGetChoice();
            switch (choice) {
                case 1:
                    ContactModel newContact = view.getContactInput();
                    db.addContact(newContact);
                    System.out.println("✅ Contact added.");
                    break;
                case 2:
                    view.showAll(db.getAllContacts());
                    break;
                case 3:
                    handleSearch();
                    break;
                case 4:
                    handleUpdate();
                    break;
                case 5:
                    handleDelete();
                    break;
                case 6:
                    handleSort();
                    break;
                case 0:
                    running = false;
                    System.out.println("👋 Goodbye!");
                    break;
                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }

    private void handleSearch() {
        String name = view.getSearchInput("name");
        ContactModel found = db.searchByName(name);
        if (found == null) {
            String phone = view.getSearchInput("phone");
            found = db.searchByPhone(phone);
            if (found == null) {
                String email = view.getSearchInput("email");
                found = db.searchByEmail(email);
            }
        }
        view.showContact(found);
    }

    private void handleUpdate() {
        String name = view.getSearchInput("name");
        ContactModel existing = db.searchByName(name);
        if (existing != null) {
            ContactModel updated = view.getContactInput();
            db.updateContact(existing, updated);
            System.out.println("✅ Contact updated.");
        } else {
            System.out.println("❌ Contact not found.");
        }
    }

    private void handleDelete() {
        String name = view.getSearchInput("name");
        ContactModel contact = db.searchByName(name);
        if (contact != null) {
            db.deleteContact(contact);
            System.out.println("🗑️ Contact deleted.");
        } else {
            System.out.println("❌ Contact not found.");
        }
    }

    private void handleSort() {
        int choice = view.getSortChoice();
        switch (choice) {
            case 1: db.sortByName(); break;
            case 2: db.sortByPhone(); break;
            case 3: db.sortByEmail(); break;
            default: System.out.println("❌ Invalid sort option.");
        }
        view.showAll(db.getAllContacts());
    }
}
