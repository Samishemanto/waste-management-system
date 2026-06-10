import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.text.Text;

/**
 * LoginView - JavaFX UI for the login screen
 */
public class LoginView extends BorderPane {
    private TextField emailField;
    private PasswordField passwordField;
    private Button loginButton;
    private Button registerButton;
    private ComboBox<String> userTypeComboBox;
    
    public LoginView() {
        setPadding(new Insets(50));
        
        // Create center VBox for login form
        VBox loginForm = new VBox(15);
        loginForm.setAlignment(Pos.CENTER);
        loginForm.getStyleClass().add("login-pane");
        loginForm.setMaxWidth(400);
        
        // Create title
        Text titleText = new Text("Waste Management System");
        titleText.getStyleClass().add("login-title");
        
        // Create form fields
        Label emailLabel = new Label("Email:");
        emailField = new TextField();
        emailField.setPromptText("Enter your email");
        
        Label passwordLabel = new Label("Password:");
        passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        
        Label userTypeLabel = new Label("I am a:");
        userTypeComboBox = new ComboBox<>();
        userTypeComboBox.getItems().addAll("Resident", "Waste Collector", "Admin");
        userTypeComboBox.setValue("Resident");
        
        // Create buttons
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        
        loginButton = new Button("Login");
        loginButton.setPrefWidth(100);
        loginButton.setOnAction(e -> handleLogin());
        
        registerButton = new Button("Register");
        registerButton.setPrefWidth(100);
        registerButton.setOnAction(e -> showRegistrationForm());
        
        buttonBox.getChildren().addAll(loginButton, registerButton);
        
        // Add components to form
        loginForm.getChildren().addAll(
            titleText,
            emailLabel, emailField,
            passwordLabel, passwordField,
            userTypeLabel, userTypeComboBox,
            buttonBox
        );
        
        // Add form to center
        setCenter(loginForm);
    }
    
    private void handleLogin() {
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        String userType = userTypeComboBox.getValue();
        
        if (email.isEmpty() || password.isEmpty()) {
            Main.showAlert(AlertType.ERROR, "Login Error", "Email and password cannot be empty.");
            return;
        }
        
        if (userType.equals("Admin") && email.equals("ADMIN") && password.equals("admin")) {
            Admin admin = Admin.getInstance();
            Main.setCurrentUser(admin);
            Main.showAdminDashboard(admin);
            return;
        }
        
        User user = Database.authenticateUser(email, password);
        
        if (user == null) {
            Main.showAlert(AlertType.ERROR, "Login Error", "Invalid email or password.");
            return;
        }
        
        // Check if user type matches
        if (userType.equals("Resident") && user instanceof Resident) {
            Main.setCurrentUser(user);
            Main.showResidentDashboard((Resident) user);
        } else if (userType.equals("Waste Collector") && user instanceof WasteCollector) {
            Main.setCurrentUser(user);
            Main.showWasteCollectorDashboard((WasteCollector) user);
        } else {
            Main.showAlert(AlertType.ERROR, "Login Error", "Selected user type does not match your account.");
        }
    }
    
    private void showRegistrationForm() {
        String userType = userTypeComboBox.getValue();
        
        if (userType.equals("Admin")) {
            Main.showAlert(AlertType.ERROR, "Registration Error", "Admin accounts cannot be registered.");
            return;
        }
        
        if (userType.equals("Resident")) {
            showResidentRegistrationDialog();
        } else if (userType.equals("Waste Collector")) {
            showWasteCollectorRegistrationDialog();
        }
    }
    
    private void showResidentRegistrationDialog() {
        // Create a dialog for resident registration
        Dialog<Resident> dialog = new Dialog<>();
        dialog.setTitle("Register New Resident");
        dialog.setHeaderText("Please enter your information");
        
        // Set the button types
        ButtonType registerButtonType = new ButtonType("Register", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(registerButtonType, ButtonType.CANCEL);
        
        // Create the registration form
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        TextField nameField = new TextField();
        nameField.setPromptText("Name");
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone Number");
        TextField addressField = new TextField();
        addressField.setPromptText("Address");
        TextField houseNumberField = new TextField();
        houseNumberField.setPromptText("House Number");
        
        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Email:"), 0, 1);
        grid.add(emailField, 1, 1);
        grid.add(new Label("Password:"), 0, 2);
        grid.add(passwordField, 1, 2);
        grid.add(new Label("Phone Number:"), 0, 3);
        grid.add(phoneField, 1, 3);
        grid.add(new Label("Address:"), 0, 4);
        grid.add(addressField, 1, 4);
        grid.add(new Label("House Number:"), 0, 5);
        grid.add(houseNumberField, 1, 5);
        
        dialog.getDialogPane().setContent(grid);
        
        // Convert the result when the register button is clicked
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == registerButtonType) {
                String name = nameField.getText().trim();
                String email = emailField.getText().trim();
                String password = passwordField.getText();
                String phone = phoneField.getText().trim();
                String address = addressField.getText().trim();
                String houseNumber = houseNumberField.getText().trim();
                
                if (name.isEmpty() || email.isEmpty() || password.isEmpty() || 
                    phone.isEmpty() || address.isEmpty() || houseNumber.isEmpty()) {
                    Main.showAlert(AlertType.ERROR, "Registration Error", "All fields are required.");
                    return null;
                }
                
                // Check if email already exists
                if (Database.findResidentByEmail(email) != null) {
                    Main.showAlert(AlertType.ERROR, "Registration Error", "Email already registered.");
                    return null;
                }
                
                return new Resident(name, email, password, phone, address, houseNumber);
            }
            return null;
        });
        
        // Show the dialog and process the result
        dialog.showAndWait().ifPresent(resident -> {
            Database.addResident(resident);
            Main.showAlert(AlertType.INFORMATION, "Registration Successful", 
                          "Resident registered successfully. You can now login.");
        });
    }
    
    private void showWasteCollectorRegistrationDialog() {
        // Create a dialog for waste collector registration
        Dialog<WasteCollector> dialog = new Dialog<>();
        dialog.setTitle("Register New Waste Collector");
        dialog.setHeaderText("Please enter your information");
        
        // Set the button types
        ButtonType registerButtonType = new ButtonType("Register", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(registerButtonType, ButtonType.CANCEL);
        
        // Create the registration form
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        TextField nameField = new TextField();
        nameField.setPromptText("Name");
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone Number");
        
        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Email:"), 0, 1);
        grid.add(emailField, 1, 1);
        grid.add(new Label("Password:"), 0, 2);
        grid.add(passwordField, 1, 2);
        grid.add(new Label("Phone Number:"), 0, 3);
        grid.add(phoneField, 1, 3);
        
        dialog.getDialogPane().setContent(grid);
        
        // Convert the result when the register button is clicked
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == registerButtonType) {
                String name = nameField.getText().trim();
                String email = emailField.getText().trim();
                String password = passwordField.getText();
                String phone = phoneField.getText().trim();
                
                if (name.isEmpty() || email.isEmpty() || password.isEmpty() || phone.isEmpty()) {
                    Main.showAlert(AlertType.ERROR, "Registration Error", "All fields are required.");
                    return null;
                }
                
                // Check if email already exists
                if (Database.findWasteCollectorByEmail(email) != null) {
                    Main.showAlert(AlertType.ERROR, "Registration Error", "Email already registered.");
                    return null;
                }
                
                return new WasteCollector(name, email, password, phone);
            }
            return null;
        });
        
        // Show the dialog and process the result
        dialog.showAndWait().ifPresent(collector -> {
            Database.addWasteCollector(collector);
            Main.showAlert(AlertType.INFORMATION, "Registration Successful", 
                          "Waste collector registered successfully. You can now login.");
        });
    }
}