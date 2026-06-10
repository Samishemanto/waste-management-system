import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * ResidentRegistrationView - JavaFX UI for resident registration
 */
public class ResidentRegistrationView extends BorderPane {
    
    private TextField nameField;
    private TextField emailField;
    private PasswordField passwordField;
    private TextField phoneField;
    private TextField addressField;
    private TextField houseNumberField;
    
    public ResidentRegistrationView() {
        setPadding(new Insets(20));
        
        // Create header
        VBox headerBox = createHeader();
        
        // Create form
        VBox formBox = createForm();
        
        // Set up layout
        setTop(headerBox);
        setCenter(formBox);
    }
    
    private VBox createHeader() {
        VBox headerBox = new VBox(10);
        headerBox.setPadding(new Insets(0, 0, 20, 0));
        headerBox.setAlignment(Pos.CENTER);
        
        Text title = new Text("Register as a Resident");
        title.getStyleClass().add("dashboard-title");
        
        Text subtitle = new Text("Please fill in your information");
        
        headerBox.getChildren().addAll(title, subtitle);
        return headerBox;
    }
    
    private VBox createForm() {
        VBox formBox = new VBox(15);
        formBox.setPadding(new Insets(10));
        formBox.setAlignment(Pos.CENTER);
        
        // Create form fields
        nameField = new TextField();
        nameField.setPromptText("Enter your name");
        nameField.setMaxWidth(400);
        
        emailField = new TextField();
        emailField.setPromptText("Enter your email");
        emailField.setMaxWidth(400);
        
        passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        passwordField.setMaxWidth(400);
        
        phoneField = new TextField();
        phoneField.setPromptText("Enter your phone number");
        phoneField.setMaxWidth(400);
        
        addressField = new TextField();
        addressField.setPromptText("Enter your address");
        addressField.setMaxWidth(400);
        
        houseNumberField = new TextField();
        houseNumberField.setPromptText("Enter your house number");
        houseNumberField.setMaxWidth(400);
        
        // Create buttons
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        
        Button registerButton = new Button("Register");
        registerButton.setOnAction(e -> handleRegister());
        
        Button cancelButton = new Button("Cancel");
        cancelButton.getStyleClass().add("cancel-button");
        cancelButton.setOnAction(e -> handleCancel());
        
        buttonBox.getChildren().addAll(registerButton, cancelButton);
        
        // Add components to the form
        formBox.getChildren().addAll(
            new Label("Full Name:"),
            nameField,
            new Label("Email Address:"),
            emailField,
            new Label("Password:"),
            passwordField,
            new Label("Phone Number:"),
            phoneField,
            new Label("Address:"),
            addressField,
            new Label("House Number:"),
            houseNumberField,
            buttonBox
        );
        
        return formBox;
    }
    
    private void handleRegister() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        String phone = phoneField.getText().trim();
        String address = addressField.getText().trim();
        String houseNumber = houseNumberField.getText().trim();
        
        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || 
            phone.isEmpty() || address.isEmpty() || houseNumber.isEmpty()) {
            Main.showAlert(AlertType.ERROR, "Registration Error", "All fields are required.");
            return;
        }
        
        // Check if email already exists
        if (Database.findResidentByEmail(email) != null) {
            Main.showAlert(AlertType.ERROR, "Registration Error", "Email already registered.");
            return;
        }
        
        // Create and register the resident
        Resident resident = new Resident(name, email, password, phone, address, houseNumber);
        Database.addResident(resident);
        
        Main.showAlert(AlertType.INFORMATION, "Registration Successful", 
                      "Resident registered successfully. You can now login.");
        closeWindow();
    }
    
    private void handleCancel() {
        closeWindow();
    }
    
    private void closeWindow() {
        Stage stage = (Stage) getScene().getWindow();
        stage.close();
    }
}