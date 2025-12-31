import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ContactApp extends Application {

    private ContactManager manager = new ContactManager();
    private ListView<String> contactList = new ListView<>();

    @Override
    public void start(Stage stage) {

        // Input fields
        TextField nameField = new TextField();
        nameField.setPromptText("Name");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TextField addressField = new TextField();
        addressField.setPromptText("Address");

        Button addButton = new Button("Add Contact");

        addButton.setOnAction(e -> {
            Contact contact = new Contact(
                    nameField.getText(),
                    phoneField.getText(),
                    emailField.getText(),
                    addressField.getText()
            );

            manager.addContact(contact);
            refreshList();

            nameField.clear();
            phoneField.clear();
            emailField.clear();
            addressField.clear();
        });

        VBox inputBox = new VBox(10,
                nameField, phoneField, emailField, addressField, addButton);

        refreshList();

        HBox root = new HBox(20, inputBox, contactList);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 600, 300);
        stage.setTitle("Contact Manager");
        stage.setScene(scene);
        stage.show();
    }

    private void refreshList() {
        contactList.getItems().clear();
        for (Contact c : manager.getContacts()) {
            contactList.getItems().add(c.toString());
        }
    }

    public static void main(String[] args) {
        launch();
    }
}