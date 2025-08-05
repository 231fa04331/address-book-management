package model;

import java.util.*;

public class ContactDatabase {
    private List<ContactModel> contacts = new ArrayList<>();

    public void addContact(ContactModel contact) {
        contacts.add(contact);
    }

    public List<ContactModel> getAllContacts() {
        return contacts;
    }

    public ContactModel searchByName(String name) {
        for (ContactModel c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) return c;
        }
        return null;
    }

    public ContactModel searchByPhone(String phone) {
        for (ContactModel c : contacts) {
            if (c.getPhone().equals(phone)) return c;
        }
        return null;
    }

    public ContactModel searchByEmail(String email) {
        for (ContactModel c : contacts) {
            if (c.getEmail().equalsIgnoreCase(email)) return c;
        }
        return null;
    }

    public void updateContact(ContactModel old, ContactModel updated) {
        old.setName(updated.getName());
        old.setPhone(updated.getPhone());
        old.setEmail(updated.getEmail());
        old.setAddress(updated.getAddress());
    }

    public void deleteContact(ContactModel contact) {
        contacts.remove(contact);
    }

    public void sortByName() {
        contacts.sort(Comparator.comparing(ContactModel::getName));
    }

    public void sortByPhone() {
        contacts.sort(Comparator.comparing(ContactModel::getPhone));
    }

    public void sortByEmail() {
        contacts.sort(Comparator.comparing(ContactModel::getEmail));
    }
}
