import java.io.*;
import java.util.ArrayList;

public class ContactManager {

    private ArrayList<Contact> contacts;
    private static final String savedContacts = "contacts.dat";

    public ContactManager() {
        contacts = new ArrayList<>();
        loadContacts();
    }

    public void addContact(Contact contact) {
        contacts.add(contact);
        saveContacts();
    }

    public ArrayList<Contact> getContacts() {
        return contacts;
    }

    private void saveContacts() {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(savedContacts))) {
            out.writeObject(contacts);
        } catch (IOException e) {
            System.out.println("Error saving contacts.");
        }
    }

    private void loadContacts() {
        File file = new File(savedContacts);
        if (!file.exists()) return;

        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(savedContacts))) {
            contacts = (ArrayList<Contact>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading contacts.");
        }
    }
}